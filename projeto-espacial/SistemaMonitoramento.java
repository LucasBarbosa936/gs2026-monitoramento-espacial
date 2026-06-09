import java.util.Scanner;

public class SistemaMonitoramento {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Sensor t = new SensorTemperatura();
        Sensor p = new SensorPressao();
        Sensor r = new SensorRadiacao();

        int op;
        do {
            System.out.println("\n1 Sensores | 0 Sair");
            op = sc.nextInt();
            if(op==1){
                System.out.println("Temp: "+t.lerValor());
                System.out.println("Pressao: "+p.lerValor());
                System.out.println("Radiacao: "+r.lerValor());
            }
        } while(op!=0);

        sc.close();
    }
}