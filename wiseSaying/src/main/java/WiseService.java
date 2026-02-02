import java.util.Scanner;

public class WiseService{
    //CRUD기능 제작
    Scanner sc = new Scanner(System.in);
    WiseRepository wr = new WiseRepository();
    String answer;
    int lastId = 0;
    public void run(){
        System.out.println("== 명언 앱 ==");
        app();
    }

    void app(){
        while(true){

            System.out.print("명령) ");
            answer = sc.nextLine();
            if(answer.equals("등록")){

                create();
            }
            if(answer.equals("목록")){

                read();
            }
            if(answer.equals("삭제")){

                delete();
            }
            if(answer.equals("수정")){

                update();
            }
            if(answer.equals("종료")){

                break;
            }
        }

    }
    void create(){
        Wise wise = new Wise();
        System.out.println("명언 : ");
        wise.setWise(sc.nextLine());
        System.out.println("작가 : ");
        wise.setAuthor(sc.nextLine());
        wise.setId(++lastId);
        wr.wiseList.add(wise);
        System.out.println(("%d번 명언이 등록되었습니다.").formatted(lastId));
    }
    void read(){
        System.out.println("--------------");
        for(int i = wr.wiseList.size(); i>0; i--){
            System.out.println(("%d / %s / %s").formatted(wr.wiseList.get(i-1).id,wr.wiseList.get(i-1).author,wr.wiseList.get(i-1).wise));

        }
    }
    void delete() {
        System.out.print("삭제? id=");
        int delId = Integer.parseInt(sc.nextLine());

        boolean found = false;

        for (int i = 0; i < wr.wiseList.size(); i++) {
            if (wr.wiseList.get(i).getId() == delId) {
                wr.wiseList.remove(i);

                System.out.println(delId + "번 명언이 삭제되었습니다.");
                found = true;
                break; //삭제한다면 루프를 계속 돌필요 없다
            }
        }

        if (!found) {
            System.out.println(delId + "번 명언은 존재하지 않습니다.");
        }
    }
    void update(){
        int updateId;
        boolean found = false;
        System.out.print("수정?id=");
        updateId = Integer.parseInt(sc.nextLine());
        for(int i =0; i<wr.wiseList.size(); i++){
            if(wr.wiseList.get(i).getId() == updateId){
                found = true;
                System.out.println(("명언(기존) : %s").formatted(wr.wiseList.get(i).getWise()));
                System.out.print("명언 : ");
                wr.wiseList.get(i).setWise(sc.nextLine());
                System.out.println(("작가(기존) : %s").formatted(wr.wiseList.get(i).getAuthor()));
                System.out.print("작가 : ");
                wr.wiseList.get(i).setAuthor(sc.nextLine());
                break;
            }
        }
        if(found){

        }
    }
}