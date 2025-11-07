package h1;

    public class H1_main {
        public static void main(String[] args) {

            double guthaben = -100;
            double monEingang = 200;
            int rating = -2;
            boolean warnhinweis;
            boolean negativ;

            // Regel 1: Guthaben < 0 → negativ = true, sonst false
            if (guthaben < 0) {
                negativ = true;
            } else {
                negativ = false;
            }

            // Regel 2 und 3: Guthaben > 0 oder Guthaben == 0
            if (guthaben > 0) {
                rating = rating + 3;
            } else if (guthaben == 0) {
                rating = rating + 2;
            }

            // Regel 4: Guthaben < 0 und monEingang >= |guthaben|
            if (guthaben < 0 && monEingang >= -guthaben) {
                rating = rating + 1;
            }

            // Regel 5: Guthaben < 0 und monEingang < |guthaben|
            if (guthaben < 0 && monEingang < -guthaben) {
                rating = rating - 1;
            }

            // Regel 6: Guthaben < 0, monEingang < |guthaben| und rating < 0 → warnhinweis = true
            // sonst warnhinweis = false
            if (guthaben < 0 && monEingang < -guthaben && rating < 0) {
                warnhinweis = true;
            } else {
                warnhinweis = false;
            }

            System.out.println("Guthaben: " + guthaben);
            System.out.println("Monatlicher Eingang: " + monEingang);
            System.out.println("Rating: " + rating);
            System.out.println("Negativ: " + negativ);
            System.out.println("Warnhinweis: " + warnhinweis);
        }
    }


