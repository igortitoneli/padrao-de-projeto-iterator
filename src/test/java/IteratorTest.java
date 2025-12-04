import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class IteratorTest {

    @Test
    public void test() {
        NameCollection col = new NameCollection();
        col.add("Igor");
        col.add("Marco");
        col.add("Christian");

        Iterator<String> it = col.iterator();

        assertEquals("Igor", it.next());
        assertEquals("Marco", it.next());
        assertEquals("Christian", it.next());
    }
}
