import com.popoline.core.Tuto;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TutoTest {

    @Test
    public void testInitialState() {
        Tuto t = new Tuto();

        assertFalse(t.isMissionCafeActive());
        assertFalse(t.isMissionCafeTerminee());
        assertFalse(t.isMissionBureauActive());
        assertFalse(t.isMissionBureauTerminee());
    }

    @Test
    public void testActivateCafeMission() {
        Tuto t = new Tuto();
        t.setMissionCafeActive(true);

        assertTrue(t.isMissionCafeActive());
        assertFalse(t.isMissionCafeTerminee());
    }
}
