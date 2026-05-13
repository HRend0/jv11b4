interface Connectable {
    void connectWifi();
}

interface Chargeable {
    void charge();
}

abstract class Device {
    protected int id;
    protected String name;

    public Device(int id, String name) {
        this.id = id;
        this.name = name;
    }

    abstract void turnOn();
    abstract void turnOff();

    public void showInfo() {
        System.out.println("Thiết bị: " + name + " (ID: " + id + ")");
    }
}

class SmartPhone extends Device implements Connectable, Chargeable {
    public SmartPhone(int id, String name) {
        super(id, name);
    }

    @Override
    void turnOn() { System.out.println(name + " đang khởi động Android/iOS..."); }

    @Override
    void turnOff() { System.out.println(name + " đang tắt nguồn..."); }

    @Override
    public void connectWifi() { System.out.println(name + " đã kết nối Wifi băng tần 5GHz."); }

    @Override
    public void charge() { System.out.println(name + " đang sạc nhanh 65W..."); }
}

class Laptop extends Device implements Connectable, Chargeable {
    public Laptop(int id, String name) {
        super(id, name);
    }

    @Override
    void turnOn() { System.out.println(name + " đang mở nắp và khởi động Windows..."); }

    @Override
    void turnOff() { System.out.println(name + " đang Shutdown..."); }

    @Override
    public void connectWifi() { System.out.println(name + " đã kết nối Wifi văn phòng."); }

    @Override
    public void charge() { System.out.println(name + " đang sạc qua cổng Type-C..."); }
}

class Television extends Device implements Connectable {
    public Television(int id, String name) {
        super(id, name);
    }

    @Override
    void turnOn() { System.out.println(name + " đang hiển thị logo Smart TV..."); }

    @Override
    void turnOff() { System.out.println(name + " đã ngắt màn hình."); }

    @Override
    public void connectWifi() { System.out.println(name + " đã kết nối Wifi để xem Youtube."); }
}

public class b4 {
    public static void main(String[] args) {
        Device[] list = {
                new SmartPhone(1, "iPhone 15"),
                new Laptop(2, "MacBook M3"),
                new Television(3, "Sony Bravia 4K")
        };

        System.out.println("===== QUẢN LÝ THIẾT BỊ ĐIỆN TỬ =====");

        for (Device d : list) {
            d.showInfo();
            d.turnOn();

            if (d instanceof Connectable) {
                ((Connectable) d).connectWifi();
            }

            if (d instanceof Chargeable) {
                ((Chargeable) d).charge();
            }

            d.turnOff();
            System.out.println("------------------------------------");
        }
    }
}