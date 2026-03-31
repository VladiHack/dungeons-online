package bg.sofia.uni.fmi.mjt.dungeons.game.player;

import bg.sofia.uni.fmi.mjt.dungeons.constants.validation.ValidationMessageTemplates;
import bg.sofia.uni.fmi.mjt.dungeons.constants.validation.ValidationSubjects;
import bg.sofia.uni.fmi.mjt.dungeons.game.item.Item;
import bg.sofia.uni.fmi.mjt.dungeons.game.validator.ArgumentValidator;
import bg.sofia.uni.fmi.mjt.dungeons.game.validator.BackpackValidator;
import bg.sofia.uni.fmi.mjt.dungeons.game.validator.IndexValidator;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Random;

public class Backpack {

    private static final int INDEX_OFFSET = 1;
    private static final Random RANDOM = new Random();

    private final int capacity;
    private final List<Item> items;

    public Backpack(int capacity) {
        BackpackValidator.validateCapacity(capacity);

        this.capacity = capacity;
        this.items = new ArrayList<>();
    }

    public void addItem(Item item) {
        ArgumentValidator.requireNonNull(item, ValidationSubjects.ITEM + ValidationMessageTemplates.MUST_NOT_BE_NULL);
        BackpackValidator.validateAddItem(items.size(), capacity);
        items.add(item);
    }

    public void removeItem(Item item) {
        ArgumentValidator.requireNonNull(item, ValidationSubjects.ITEM + ValidationMessageTemplates.MUST_NOT_BE_NULL);
        BackpackValidator.validateContainsItem(items, item);
        items.remove(item);
    }

    public Optional<Item> dropRandomItem() {
        if (items.isEmpty()) {
            return Optional.empty();
        }

        int index = RANDOM.nextInt(items.size());
        return Optional.of(items.remove(index));
    }

    public List<Item> getItems() {
        return List.copyOf(items);
    }

    public Item getItemAt(int index1Based) {
        IndexValidator.validate1BasedIndex(index1Based, size());
        return items.get(index1Based - INDEX_OFFSET);
    }

    public Item removeItemAt(int index1Based) {
        IndexValidator.validate1BasedIndex(index1Based, size());
        return items.remove(index1Based - INDEX_OFFSET);
    }

    public int size() {
        return items.size();
    }

    public int capacity() {
        return capacity;
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }
}