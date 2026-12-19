package mn.edu.must.sqat;

/** Лаб 15 — Энгийн тооны машин. */
public final class Calculator {

    /** Хоёр тооны нийлбэр. */
    public int add(int a, int b) {
        return a + b;
    }

    /** Хоёр тооны ялгавар. */
    public int subtract(int a, int b) {
        return a - b;
    }

    /**
     * Хоёр тооны үржвэрийг буцаана.
     * Үржвэр int мужаас хэтэрвэл Java-ийн дүрмээр доод 32 битийг буцаана.
     */
    public int multiply(int a, int b) {
        return a * b;
    }

    /**
     * Бүхэл хуваалтын үр дүнг тэг рүү чиглүүлэн тасална.
     * Java-ийн int дүрмээр {@code Integer.MIN_VALUE / -1} нь {@code Integer.MIN_VALUE} буцаана.
     *
     * @throws IllegalArgumentException хуваарь тэг үед
     */
    public int divide(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("0-д хуваах боломжгүй");
        }
        return a / b;
    }

    /**
     * a нь b-ийн хэдэн хувь болохыг бутархай утгаар буцаана.
     * Лабораторийн шаардлагаар энэ үйлдэлд хуваарь тэг үед 0.0 буцаана.
     * {@link #divide(int, int)} нь тэг хуваарьт IllegalArgumentException шиддэг.
     */
    public double percentOf(int a, int b) {
        if (b == 0) {
            return 0;
        }
        return a * 100.0 / b;
    }
}
