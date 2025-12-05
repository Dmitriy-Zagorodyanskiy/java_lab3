package lab3.Zagorodyanskiy;

import java.util.*;

public class MyList extends ArrayList<Student> implements Iterable<Student> {
    
    // Конструктор за замовчуванням
    public MyList() {
        super();
    }
    
    // Конструктор з колекції
    public MyList(Collection<? extends Student> c) {
        super(c);
    }
    
    // Метод для обходу елементів у зворотному порядку
    public Iterable<Student> reverseIterable() {
        return new Iterable<Student>() {
            @Override
            public Iterator<Student> iterator() {
                return new Iterator<Student>() {
                    private int currentIndex = size() - 1;
                    
                    @Override
                    public boolean hasNext() {
                        return currentIndex >= 0;
                    }
                    
                    @Override
                    public Student next() {
                        if (!hasNext()) {
                            throw new NoSuchElementException();
                        }
                        return get(currentIndex--);
                    }
                    
                    @Override
                    public void remove() {
                        throw new UnsupportedOperationException("Remove not supported");
                    }
                };
            }
        };
    }
    
    // Метод для обходу елементів у випадковому порядку
    public Iterable<Student> randomIterable() {
        return new Iterable<Student>() {
            @Override
            public Iterator<Student> iterator() {
                // Створюємо копію списку, щоб не змінювати оригінал
                List<Student> shuffledList = new ArrayList<>(MyList.this);
                Collections.shuffle(shuffledList);
                return shuffledList.iterator();
            }
        };
    }
    
    // Стандартний ітератор
    @Override
    public Iterator<Student> iterator() {
        return super.iterator();
    }
}