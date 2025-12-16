class Main {
  public static void main(String[] args) {
    (new Main()).init();
  }
  void print(Object o){ System.out.println(o);}
  void printt(Object o){ System.out.print(o);}

  void init(){
    String a = "tsunoda";
    System.out.println(a);
    String b = encryptionlvl1(a);
    System.out.println(b);
    String c = encryptionlvl2(b);
    System.out.println(c);
    String d = encryptionlvl3(c);
    System.out.println(d);

    String e = decryptionLvl3(d);
    System.out.println(e);
    String f = decryptionlvl2(e);
    System.out.println(f);
    String g = decryptionlvl1(f);
    System.out.println(g);


  }
  
  String encryptionlvl1(String s){
    String a = "";
    String b = "";
    String c = "";
    String build = "";

    for(int i=0; i<3; i++){
      a += s.substring(i,i+1);
    }

    for(int i=s.length()-3;i<s.length();i++){
      b += s.substring(i,i+1);
    }

    for(int i=3;i<s.length()-3;i++){
      c += s.substring(i,i+1);
    }

    return b+c+a;

  }

  String encryptionlvl2(String s){
    String build = "";
    for(int i=0;i<s.length();i++){
      char a = s.charAt(i);
      int ascii = (int)a;
      ascii += 1+i;
      build += (char)ascii;
    }
    return build;


  }

  String encryptionlvl3(String s) {
   String result = "";
   for (int i = 0; i < s.length(); i++) {
    char ch = s.charAt(i);
    if (i % 2 == 1) {
    int ascii = (int) ch;
    ascii = ascii * 2; 
    ch = (char) ascii;     
  }
    result += ch;
  }
    return result;
  }
// my dumbass realized that we could js use substring after Mr.Castro told me
  String decryptionlvl1(String s){
    int len = s.length();

    String b = s.substring(0, 3);
    String c = s.substring(3, len - 3); 
    String a = s.substring(len - 3, len);

    return a + c + b; 
}

String decryptionlvl2(String s){
    String build = "";
    for(int i = 0; i < s.length(); i++){
        char a = s.charAt(i);
        int ascii = (int) a;
        ascii -= 1+i ;  
        build += (char) ascii;
    }
    return build;
}

  String decryptionLvl3(String encrypted) {
    String result = "";

    for (int i = 0; i < encrypted.length(); i++) {
        char ch = encrypted.charAt(i);

        if (i % 2 == 1) {
            int ascii = (int) ch;
            ascii = ascii / 2;
            ch = (char) ascii;
        }

        result += ch;
    }

    return result;
}


  
}