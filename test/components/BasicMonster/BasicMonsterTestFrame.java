package components.BasicMonster;

/**
 * Customized JUnit test fixture for {@code Program1Parse1}.
 */
public class BasicMonsterTestFrame extends BasicMonsterTest {

    @Override
    protected final BasicMonster constructorTest() {
        return new BasicMonster1L();
    }
}
