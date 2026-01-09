package Basic;

class Box<T>{
    private T value;

    Box(T value){
        this.value = value;
    }

    void set(T value){
        this.value =value;
    }

    T get(){
        return value;
    }
}

public class Main8 {
    public static void main(String[] args) {

        Box<String> stringBox = new Box<>("Welcome");
        Box<Integer> integerBox = new Box<>(99);

        stringBox.set("welcome our project");
        integerBox.set(999);

        System.out.println("StringBox = " + stringBox.get());
        System.out.println("IntBox = " + integerBox.get());

    }
}
