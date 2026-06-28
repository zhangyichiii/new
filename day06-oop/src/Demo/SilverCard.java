//package Demo;
//
//import lombok.AllArgsConstructor;
//import lombok.Data;
//import lombok.NoArgsConstructor;
//
//@Data
//@AllArgsConstructor
//@NoArgsConstructor
//public class SilverCard extends Card{
//    @Override
//    public void consume(double money){
//        System.out.println("当前价格："+money);
//        System.out.println("使用银卡消费："+money*0.9);
//        if(getMoney()<money*0.9){
//            System.out.println("余额不足");
//        }
//        setMoney(getMoney()-money*0.9);
//    }
//}
