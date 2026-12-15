//Level 1

class Main {
  public static void main(String[] args) {
    (new Main()).init();
  }
  void print(Object o){ System.out.println(o);}
  void printt(Object o){ System.out.print(o);}

  void init(){
    char[] sub = new char[13];
    sub[0] = 'a';
    sub[1] = 'b';
    sub[2] = 'c';
    sub[3] = 'd';
    sub[4] = 'e';
    sub[5] = 'f';
    sub[6] = 'g';
    sub[7] = 'h';
    sub[8] = 'i';
    sub[9] = 'j';
    sub[10] = 'k';
    sub[11] = 'l';
    sub[12] = 'm';
    sub[13] = 'n';
    sub[14] = 'o';
    sub[15] = 'p';
    sub[16] = 'q';
    sub[17] = 'r';
    sub[18] = 's';
    sub[19] = 't';
    sub[20] = 'u';
    sub[21] = 'v';
    sub[22] = 'w';
    sub[23] = 'x';
    sub[24] = 'y';
    sub[25] = 'z';


    char[] sub2 = new char[13];
    sub2[0] = '\u1FB2';  
    sub2[1] = '\u0253';  
    sub2[2] = '\u21BB';  
    sub2[3] = '\u3109';  
    sub2[4] = '\u0E8D';  
    sub2[5] = '\u0586';
    sub2[6] = '\u31A3';
    sub2[7] = '\u210E';
    sub2[8] = '\u03CA';
    sub2[9] = '\u21B2';
    sub2[10] = '\u2222';
    sub2[11] = '\u2224';
    sub2[12] = '\u0D2E';
    sub2[13] = '\u03C0';
    sub2[14] = '\u03B8';
    sub2[15] = '\u01F7';
    sub2[16] = '\u0566';
    sub2[17] = '\u0580';
    sub2[18] = '\u0950';
    sub2[19] = '\u0961';
    sub2[20] = '\u0941';
    sub2[21] = '\u057E';
    sub2[22] = '\u057A';
    sub2[23] = '\u03EB';
    sub2[24] = '\u03D1';
    sub2[25] = '\u18A8';

    print(indexOf('e',sub));
    print(indexOf('\u2836',sub2));
    
    String file = Input.readFile("Original.txt");
    String encodedMsg = subEncryption(file,sub,sub2);
    Input.writeFile("Encode.txt",encodedMsg);

    String decodedMsg = subEncryption(encodedMsg, sub2, sub);
    Input.writeFile("Decode.txt", decodedMsg);
  }

  String subEncryption(String s, char[] sub, char[] sub2){
    String bld="";
    char ch ='\0';
    int index=0;
    for(int x=0; x<=s.length()-1; x++){
      ch=s.charAt(x);
      index=indexOf(ch,sub);
      if(index!=-1){
        bld+=sub2[index];
      }
      else{
        bld+=ch;
      }
    }
    return bld;
  }
  
  int indexOf(char ch, char[] arry){
    for(int x=0; x<=arry.length-1; x++){
      if(arry[x]==ch){
        return x;
      }
    }
    return -1;
  }
  int randInt(int lower, int upper){
    int range = upper - lower;
    return (int)(Math.random()*range+lower);
  }

}

//Level 2

class Main {
  public static void main(String[] args) {
    (new Main()).init();
  }
  void print(Object o) {
    System.out.println(o);
  }

 void init() {
    String file = Input.readFile("Original.txt");

    String encodedMsg = encrypt(file);
    Input.writeFile("Encode.txt", encodedMsg);

    String decodedMsg = decrypt(encodedMsg);
    Input.writeFile("Decode.txt", decodedMsg);
  }

  String encrypt(String s){
    String bld="";
    for(int x=0; x < s.length(); x+=2){
      if (x + 1 < s.length()) {
        bld += s.charAt(x + 1);
      }
      bld += s.charAt(x);
    }
  }

  String finalmsg="";
  for(int x = 0; x < bld.length(); x++){
    finalmsg += bld.charAt(x);
    finalmsg += 'X';
    }
    return finalmsg;

  String decrypt(String s){
    String bld="";
    
    for(int x=0; x < s.length(); x+=2){
      bld += s.charAt(x);
    }
  }

  String finalmsg="";
  for(int x = 0; x < bld.length(); x+=2){
    if (x + 1 < bld.length()) {
      finalmsg += bld.charAt(x+1);
      }
      finalmsg += bld.charAt(x);
    }

    return finalmsg;
  }


