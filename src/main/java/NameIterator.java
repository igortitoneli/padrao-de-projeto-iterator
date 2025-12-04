import java.util.List;

public class NameIterator implements Iterator<String> {

    private final List<String> list;
    private int index = 0;

    public NameIterator(List<String> list) {
        this.list = list;
    }

    @Override
    public boolean hasNext() {
        return index < list.size();
    }

    @Override
    public String next() {
        return list.get(index++);
    }
}