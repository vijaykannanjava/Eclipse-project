class Facebookv1{
    public void login(){
        System.out.println("login done");
    }
     public void message(){
        System.out.println("message sent");
    }
     public void like(){
        System.out.println("like done");
    }
     public void logout(){
        System.out.println("loggedout");
    }
}
class Facebookv2 extends Facebookv1 {
     public void reel(){
        System.out.println("reels uploaded");
    }
     public void story(){
        System.out.println("story uploaded");
    }
}        

public class MainOfFacebook {
	  public static void main(String[]args){
	        Facebookv1 fv1= new Facebookv1();
	        fv1.login();
	        fv1.message();
	        fv1.like();
	        fv1.logout();
	        System.out.println("---------");
	        Facebookv2 fv2= new Facebookv2();
	        fv2.story();
	        fv2.reel();
	    }
	}
	

