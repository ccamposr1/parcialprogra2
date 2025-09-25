package game;

@FunctionalInterface
public interface DamageRule {
    int calculate(int baseDamage);
}
