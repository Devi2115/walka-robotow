class Robot {
    String nazwa;
    int punktyZycia;
    int silaAtaku;

    Robot(String nazwa, int punktyZycia, int silaAtaku) {
        this.nazwa = nazwa;
        this.punktyZycia = punktyZycia;
        this.silaAtaku = silaAtaku;
    }

    void atakuj(Robot cel) {
        cel.punktyZycia = cel.punktyZycia - silaAtaku;
    }
}


class RobotStrzelec extends Robot {

    int amunicja;

    RobotStrzelec(String nazwa, int punktyZycia, int silaAtaku, int amunicja) {
        super(nazwa, punktyZycia, silaAtaku);
        this.amunicja = amunicja;
    }

    void atakuj(Robot cel) {

        if (amunicja > 0) {

            System.out.println(nazwa + " strzela!");

            cel.punktyZycia = cel.punktyZycia - silaAtaku * 2;

            amunicja--;

            System.out.println("Pozostala amunicja: " + amunicja);

        } else {

            System.out.println(nazwa + " nie ma amunicji.");

            cel.punktyZycia = cel.punktyZycia - silaAtaku;
        }
    }
}


class RobotObronny extends Robot {

    RobotObronny(String nazwa, int punktyZycia, int silaAtaku) {
        super(nazwa, punktyZycia, silaAtaku);
    }

    void otrzymajAtak(int obrazenia) {

        int losowaLiczba = (int)(Math.random() * 100);

        if (losowaLiczba < 30) {

            System.out.println(nazwa + " zablokowal atak!");

        } else {

            punktyZycia = punktyZycia - obrazenia;
        }
    }

    void atakuj(Robot cel) {

        if (cel instanceof RobotObronny) {

            RobotObronny obronny = (RobotObronny) cel;

            obronny.otrzymajAtak(silaAtaku);

        } else {

            cel.punktyZycia = cel.punktyZycia - silaAtaku;
        }
    }
}


public class WalkaRobotow {

    public static void main(String[] args) {

        RobotStrzelec robot1 = new RobotStrzelec(
                "Robot Strzelec",
                100,
                10,
                3
        );

        RobotObronny robot2 = new RobotObronny(
                "Robot Obronny",
                100,
                8
        );

        int tura = 1;

        while (robot1.punktyZycia > 0 && robot2.punktyZycia > 0) {

            System.out.println();
            System.out.println("===== TURA " + tura + " =====");

            // Atak strzelca
            robot1.atakuj(robot2);

            if (robot2.punktyZycia < 0) {
                robot2.punktyZycia = 0;
            }

            System.out.println(
                    robot2.nazwa + " HP: " + robot2.punktyZycia
            );

            // Sprawdzenie czy robot obronny zyje
            if (robot2.punktyZycia <= 0) {
                break;
            }

            // Atak robota obronnego
            robot2.atakuj(robot1);

            if (robot1.punktyZycia < 0) {
                robot1.punktyZycia = 0;
            }

            System.out.println(
                    robot1.nazwa + " HP: " + robot1.punktyZycia
            );

            tura++;
        }

        System.out.println();
        System.out.println("===== KONIEC WALKI =====");

        if (robot1.punktyZycia > 0) {
            System.out.println("Wygral " + robot1.nazwa);
        } else {
            System.out.println("Wygral " + robot2.nazwa);
        }
    }
}