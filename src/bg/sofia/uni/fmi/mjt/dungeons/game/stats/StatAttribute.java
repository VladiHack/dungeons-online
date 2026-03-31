package bg.sofia.uni.fmi.mjt.dungeons.game.stats;

import bg.sofia.uni.fmi.mjt.dungeons.constants.validation.ValidationMessageTemplates;
import bg.sofia.uni.fmi.mjt.dungeons.constants.validation.ValidationSubjects;
import bg.sofia.uni.fmi.mjt.dungeons.game.validator.ArgumentValidator;
import bg.sofia.uni.fmi.mjt.dungeons.game.view.StatAttributeRenderer;

public class StatAttribute {

    private int current;
    private int max;

    private StatAttribute() {
    }

    public StatAttribute(int max) {
        this.max = ArgumentValidator.requirePositive(max,
                ValidationSubjects.ATTRIBUTE_MAX + ValidationMessageTemplates.MUST_BE_POSITIVE);
        this.current = max;
    }

    public static StatAttribute zeroAllowed(int max) {
        ArgumentValidator.requireNonNegative(max,
                ValidationSubjects.ATTRIBUTE_MAX + ValidationMessageTemplates.MUST_BE_NON_NEGATIVE);

        StatAttribute attr = new StatAttribute();
        attr.max = max;
        attr.current = max;
        return attr;
    }

    public int getCurrent() {
        return current;
    }

    public int getMax() {
        return max;
    }

    public void increase(int amount) {
        ArgumentValidator.requireNonNegative(amount,
                ValidationSubjects.ATTRIBUTE_AMOUNT + ValidationMessageTemplates.MUST_BE_NON_NEGATIVE);
        current = Math.min(max, current + amount);
    }

    public void decrease(int amount) {
        ArgumentValidator.requireNonNegative(amount,
                ValidationSubjects.ATTRIBUTE_AMOUNT + ValidationMessageTemplates.MUST_BE_NON_NEGATIVE);
        current = Math.max(0, current - amount);
    }

    public boolean isEmpty() {
        return current == 0;
    }

    public void increaseMax(int amount) {
        ArgumentValidator.requireNonNegative(amount,
                ValidationSubjects.ATTRIBUTE_AMOUNT + ValidationMessageTemplates.MUST_BE_NON_NEGATIVE);
        max += amount;
        current += amount;
    }

    public void restoreToMax() {
        current = max;
    }

    public String render() {
        return StatAttributeRenderer.render(this);
    }
}
