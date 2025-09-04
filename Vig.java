public class Vig {
public static String genKey(String ct,String k){
	for(int i=0;;i++) {
	if(ct.length()==k.length()) break;
	k+= k.charAt(i);
	}
	return k;
}
public static String decrypt(String ct, String k) {
	String pt= "";
  	for(int i=0;i<ct.length();i++) {
  	  pt+= (char)((((ct.charAt(i)-k.charAt(i))+26)%26)+97);
  	}
  	return pt;
 }
 public static void main(String[] args) {
 	String ct= "LXFOPVEFRNHR".toLowerCase();
 	String k= genKey(ct, "Lemon".toLowerCase());
 	String pt= decrypt(ct,k);
 	System.out.println(pt);
 }
}
