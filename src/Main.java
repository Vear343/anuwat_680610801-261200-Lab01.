import java.awt.Color;

public class Main {
    public static void main(String[] args) {
        Turtle.refreshMode(2);          // draw everything at once (fast)
        Turtle alexander_3rd = new Turtle();
        alexander_3rd.speed(0);
        alexander_3rd.hide();

        // ลำต้นสูง 90
        alexander_3rd.penColor("saddlebrown");
        alexander_3rd.width(2);
        for (int y = -200; y < -110; y++) {
            alexander_3rd.up();
            alexander_3rd.setPosition(-15, y);
            alexander_3rd.down();
            alexander_3rd.setPosition(15, y);
        }

        // ชั้นของใบไม้ วาดจากบนลงล่าง
        for (int tier = 2; tier >= 0; tier--) {
            int topY = 140 - 75 * tier;             // จุดเริ่มชั้น
            double maxHalf = 50 + 25 * tier;        // แคบลงครึ่งนึงที่ชั้นล่าง

            for (int row = 0; row < 100; row++) {
                double y = topY - row;
                double half = maxHalf * row / 100.0; // กว้างขึ้นทุกๆแถว

                alexander_3rd.penColor("forestgreen");
                alexander_3rd.width(2);
                alexander_3rd.up();
                alexander_3rd.setPosition(-half, y);
                alexander_3rd.down();
                alexander_3rd.setPosition(half, y);

                // ถ้าตำแหน่งแถวคือ 40 หรือ 80 วางบอลประดับไว้บนต้นไม้
                if (row == 40 || row == 80) {
                    if (tier % 2 == 0) {
                        alexander_3rd.up();
                        alexander_3rd.setPosition(-half / 2, y);
                        alexander_3rd.dot("red", 12);
                    } else {
                        alexander_3rd.up();
                        alexander_3rd.setPosition(half / 2, y);
                        alexander_3rd.dot("gold", 12);
                    }
                }
            }
        }

        // ว่างดาวไว้บนสุด
        alexander_3rd.up();
        alexander_3rd.setPosition(-10, 120);
        alexander_3rd.setDirection(90);
        alexander_3rd.penColor("gold");
        alexander_3rd.width(10);
        alexander_3rd.right(15);
        alexander_3rd.down();

        for (int i = 0; i < 5; i++) {
            alexander_3rd.forward(35);
            alexander_3rd.right(144);
        }
        Turtle.update();
    }
}