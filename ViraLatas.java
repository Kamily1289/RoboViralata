import robocode.*;
import java.awt.Color;

public class ViraLatas extends AdvancedRobot {

    public void run() {

        // Define as cores do robô
        setColors(Color.blue, Color.yellow, Color.blue, Color.yellow, Color.blue);

        // Faz o radar girar independente do corpo do robô
        setAdjustRadarForRobotTurn(true);

        while (true) {
            turnRadarRight(360);  // Gira o radar para procurar inimigos
            ahead(100);           // Anda para frente
            turnRight(90);        // Vira 90 graus
        }
    }

    // Quando o radar encontra um inimigo
    public void onScannedRobot(ScannedRobotEvent e) {
        fire(2);  // Atira com potência média
    }

    // Quando for atingido por um tiro
    public void onHitByBullet(HitByBulletEvent e) {
        turnRight(45);  // Muda de direção
        ahead(150);     // Anda para sair da linha de tiro
    }

    // Quando bater na parede
    public void onHitWall(HitWallEvent e) {
        back(100);      // Anda para trás
        turnRight(90);  // Vira para não ficar preso
    }
}

