class X {
    void showX() {
        System.out.println("Class X");
    }
}

class Y extends X {
    void showY() {
        System.out.println("Class Y");
    }
}

class Z extends Y {
    void showZ() {
        System.out.println("Class Z");
    }
}

public class Main {
    public static void main(String[] args) {
        Z obj = new Z();
        obj.showX();
        obj.showY();
        obj.showZ();
    }
}
