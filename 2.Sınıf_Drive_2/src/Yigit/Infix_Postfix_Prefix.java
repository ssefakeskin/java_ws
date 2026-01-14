package Yigit;

public class Infix_Postfix_Prefix {
    //prefix-->işlem sağdan sola ilerler(işlem işlenen işlenen)
    //+23*5=15+2-->17
    //*+235=*55-->25
    
    //ınfix-->işlem öncelik sırasına göre ve soldan sağa doğru ilerler(işlenen işlem işlenen)
    //paranteze ihtiyaç duyan tek gösterim şeklidir
    
    
    //postfix-->işlem soldan sağa ilerler(işlenen işlenen işlem)
    //23+5*=55*-->25
    
    
    
    // *postfix and prefix gösterimler ile parantez kullanılmasına gerek yoktur
    /*
    Infix, Prefix, Postfix İşlemleri
    
          Parantez
          Üs Alma
          Çarpma /Bölme
          Toplama/Çıkarma
    
    *Parantezsiz ve aynı önceliğe sahip işlemcilerde soldan sağa doğru yapılır (üs hariç).
    *üs almada sağdan sola doğrudur A-B+C öncelik(A-B)+C şeklindedir
    --> A^B^C de ise A^(B^C) şeklindedir
    */
    
    /*
    INFIXTEN PREFIXE DÖNÜŞÜM-->her operatörü kendi işlenenlerinin soluna taşı ve parantezleri kaldır
    ör_
    (A+B)*(C+D) -->*+AB+CD
    
    INFIXTEN POSTFİXE DÖNÜŞÜM-->her operatörü kendi işlenenlerinin sağına taşı ve parantezleri kaldır
    ör_
    (((A+B)*C)-((D+E)/F))--> AB+C*DE+F/-
    
    **ikisindede bir parantez atla**
    */
/*
    parantezsiz arada operatörlüyü operatörü sonda hale çevirme
    
Okunan   Yığıt (Stack)	   Çıktı /Operatör sonda ifade (Postfix)
   a		                  a
______________________________________________    
   +	       +	          a
______________________________________________
   b	       +	         a b
______________________________________________   
   *	      + *	         a b
______________________________________________   
   c	      + *	        a b c
______________________________________________
   -	      + *	        a b c
______________________________________________    
	       +                a b c *
______________________________________________    
	                        a b c * +
______________________________________________    
d	       -	        a b c * + d-(sonuç)
______________________________________________    
    */
    
    //ÇEVRİMLERİ DRİVEDAN NOT AL
    
    
}
