package bagli_liste;
public class bagli_liste {
bas=null;
son=null;
    
}


public void basaekle(eleman yeni){
    if (bas==null) {
        bas=yeni;
        son=yeni;

    }
else{
yeni.ileri=bas;
bas=yeni;
 }
}


public void sonaekle(eleman yeni){
 if (bas==null) {
        bas=yeni;
        son=yeni;

    }
else{
son.ileri=yeni;
son=yeni;
 }

}


public eleman bastansil(){
eleman temp=bas;
    if (bas!=null) {
        bas=bas.ileri;
return temp;
    }

else{
son=null;
return null;


}


public eleman sondansil(eleman yeni){
eleman tmp=bas,once=null,silinen=son;
    while (tmp!=son) {        
        once=tmp;
tmp=tmp.ileri;
    }
    if (once==null) {
        bas=null;
son=null;

    }

}

      
    
}
