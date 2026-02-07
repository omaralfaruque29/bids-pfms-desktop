//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        ProvidentFund providentFund = new ProvidentFund();
        providentFund.getProvidentFund(4107);
        //providentFund.sendPFtoEmail();
        providentFund.createReport();
    }
}