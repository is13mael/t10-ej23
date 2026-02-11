import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class App {
    public static void main(String[] args) throws Exception {
        Random r = new Random();

        final int dama = 9;
        final int torre = 5;
        final int alfil = 3;
        final int caballo = 1;
        final int peon = 2;

        int maxDamas = 1;
        int maxTorres = 2;
        int maxAlfiles = 2;
        int maxCaballo = 2;
        int maxPeom = 8;

        int capturas = r.nextInt(16);

        List<String> piezasCapturadas = new ArrayList<>();
        int puntosTotales = 0;

        for (int i = 0; i < capturas; i++) {
            int piezas = r.nextInt(5);

            switch (piezas) {
                case 0:
                    if (maxDamas > 0) {
                        piezasCapturadas.add("Dama (" + dama + " peones)");
                        puntosTotales += dama;
                        maxDamas--;
                    }
                    break;
                case 1:
                    if (maxTorres > 0) {
                        piezasCapturadas.add("Torre (" + torre + " peones)");
                        puntosTotales += torre;
                        maxTorres--;
                    }
                    break;

                case 2:
                    if (maxAlfiles > 0) {
                        piezasCapturadas.add("Alfil (" + alfil + " peones)");
                        puntosTotales += alfil;
                        maxAlfiles--;
                    }
                    break;

                case 3:
                    if (maxCaballo > 0) {
                        piezasCapturadas.add("Caballo (" + caballo + " peones)");
                        puntosTotales += caballo;
                        maxCaballo--;
                    }
                    break;

                case 4:
                    if (maxPeom > 0) {
                        piezasCapturadas.add("Peón (" + peon + " peones)");
                        puntosTotales += peon;
                        maxPeom--;
                    }
                    break;
            }
        }
        System.out.println("Fichas capturadas por el jugador.");

        for (String pieza : piezasCapturadas) {
            System.out.println(pieza);
        }
        System.out.println("Puntos totales: " + puntosTotales + " peones.");
    }
}
