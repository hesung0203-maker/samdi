package com.example.samdiclass1.item;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@Transactional(rollbackOn = Exception.class)
@RequiredArgsConstructor
public class ForgeService {

    private final ItemRepository itemRepository;

    public void createItem(CreateitemRequest request) {

        Item foundItem = itemRepository.findByName(request.name()).orElse(null);

        if (foundItem != null) {
            throw new IllegalArgumentException(request.name() + " 이름의 아이템이 이미 있습니다.");
        }

        if (request.attackPower() <= 0) {
            throw new IllegalArgumentException("공격력은 1 이상이어야sa 합니다.");
        }

        if (request.durability() <= 0) {
            throw new IllegalArgumentException("내구도는 1 이상이어야 합니다.");
        }

        Item item = Item.builder()
                .name(request.name())
                .type(request.type())
                .attackPower(request.attackPower())
                .durability(request.durability())
                .enhanceLevel(0)
                .build();
        itemRepository.save(item);
    }

    public RemResponse findItemByName(String name) {
        Item item = itemRepository.findByName(name).orElse(null);

        if (item == null) {
            throw new IllegalArgumentException(name + "는 없는 아이템입니다.");
        }

        return RemResponse.of(item);
    }

    public RemResponse UpdateItem(Updataitem request) {
        Item item = itemRepository.findByName(request.name()).orElse(null);

        if (item == null) {
            throw new IllegalArgumentException(request.name() + "는 없는 아이템입니다.");
        }

        if (request.attackPower() <= 0) {
            throw new IllegalArgumentException("공격력은 1 이상이어야 합니다.");
        }

        item.setAttackPower(request.attackPower());
        item.setDurability(request.durability());

        itemRepository.save(item);

        return RemResponse.of(item);
    }

    //아이템 삭제
    public void deleteItem(String name) {
        Item item = itemRepository.findByName(name).orElse(null);

        if (item == null) {
            throw new IllegalArgumentException((name + "는 없는 아이템입니다."));
        }

        itemRepository.delete(item);
    }
}
