//package Demo;
//
//import lombok.AllArgsConstructor;
//import lombok.Data;
//import lombok.NoArgsConstructor;
//
//@Data
//@AllArgsConstructor
//@NoArgsConstructor
//public class GoldCard extends Card{
//    @Override
//    public void consume(double money){
//        System.out.println("当前价格："+money);
//        System.out.println("使用金卡消费："+money*0.8);
//        if(getMoney()<money*0.8){
//            System.out.println("余额不足");
//        }
//        else{
//            setMoney(getMoney()-money*0.8);
//        }
//        if(money*0.8>=200){
//            printTicket();
//        }
//        else{
//            System.out.println("无洗车票");
//        }
//    }
//
//    public void printTicket(){
//        System.out.println("打印洗车票：");
//    }
//}
