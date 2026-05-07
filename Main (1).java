void main() {
  Student[] arr = new Student[3];
  Scanner scan1 = new Scanner(System.in);
  Scanner scan2 = new Scanner(System.in);
  for(int i = 0; i < arr.length; i++){
    System.out.println("Введите ФИО:");
    String fio = scan1.nextLine();
    System.out.println("Введите год поступления:");
    int date = scan2.nextInt();
    System.out.println("Введите адресс:");
    String adr = scan1.nextLine();
    System.out.println("Введите телефон:");
    String tel = scan1.nextLine();
    System.out.println("Введите курс:");
    String k = scan1.nextLine();
    System.out.println("Введите факультет:");
    String fac = scan1.nextLine();
    arr[i] = new Student(fio, date, adr, tel, k, fac);
  }
  System.out.println();
  for(int i = 0; i < arr.length; i++){
    System.out.println(arr[i].getFio());
  }
  System.out.println("\nВведите общий факультет:");
  String a = scan1.nextLine();
  for(int i = 0; i < arr.length; i++){
    if(a.equals(arr[i].getFac())) {
      System.out.println(arr[i].getFio());
    }
  }
  System.out.println("\nВведите минимальный год:");
  int b = scan2.nextInt();
  for(int i = 0; i < arr.length; i++){
    if(b <= arr[i].getDate()) {
      System.out.println(arr[i].getFio());
    }
  }
}
class Student{
  private String fio;
  private int date;
  private String adr;
  private String tel;
  private String k;
  private String fac;
  Student(String fio, int date, String adr, String tel, String k, String fac){
    this.fio = fio;
    this.date = date;
    this.adr = adr;
    this.tel = tel;
    this.k = k;
    this.fac = fac;
  }
  String getFio(){
    return this.fio;
  }
  void setFio(String fio){
    this.fio = fio;
  }
  void setDate(int date){
    this.date = date;
  }
  int getDate(){
    return this.date;
  }
  String getAdr(){
    return this.adr;
  }
  String getTel(){
    return this.tel;
  }
  void setTel(String tel){
    this.tel = tel;
  }
  void setK(String kurs){
    this.k = k;
  }
  String getFac(){
    return this.fac;
  }
}
