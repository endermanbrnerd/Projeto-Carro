
import javax.swing.JOptionPane;

public class Carro 2.0 {
    public static void main(String[] args) {
        BYD dango = new BYD();
        String dangoarm="";

        String Modelo=JOptionPane.showInputDialog(null,"Digite o Modelo: ", "Carro BYD",3 );
        dango.setModelo(Modelo);

        int fabricação= Integer.parseInt(JOptionPane.showInputDialog(null,"Digite o ano da fabricação: ", "Carro BYD",3));
        dango.setFabricação(fabricação);

        String Nome=JOptionPane.showInputDialog(null,"Digite o nome do Carro: ", "Carro BYD",3 );
        dango.setNome(Nome);

        double Motor=Double.parseDouble(JOptionPane.showInputDialog(null,"Digite o Motor: ", "Carro BYD",3) );
        dango.setMotor(Motor);

        String Cambio=JOptionPane.showInputDialog(null,"Digite qual cambio: ","Carro BYD",3);
        dango.setCambio(Cambio);

        String Cor=JOptionPane.showInputDialog(null,"Digite a Cor: ","Carro BYD",3);
        dango.setCorDoCarro(Cor);

        int Auto=Integer.parseInt(JOptionPane.showInputDialog(null,"Quantos KM o Carro tem de autonomia: ","Carro BYD",3));
        dango.setAutonomia(Auto);

        dangoarm+= "Modelo: "+dango.getModelo()+ "\nfabricação: "+ dango.getFabricação()+ "\nNome: "+ dango.getNome()+ "\nMotor: "+ dango.getMotor()+ "\nCambio: "+ dango.getCambio()+ "\nCor: "+ dango.getCorDoCarro()+ "\nAutonomia: "+ dango.getAutonomia();
        JOptionPane.showMessageDialog(null, dangoarm,"Carro BYD" ,3);
    }
}
