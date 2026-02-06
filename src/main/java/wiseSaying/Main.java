package wiseSaying;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("== 명언 앱 ==");
        Map<Integer, String> mapNum = new HashMap<>();
        Map<Integer, String> mapSaying = new HashMap<>();
        for(int i=1; ;) {
            System.out.print("명령) ");
            String input = sc.nextLine();
            if(input.equals("등록")) {
                System.out.print("명언 : ");
                String wiseSaying = sc.nextLine();
                System.out.print("작가 : ");
                String auth = sc.nextLine();
                mapNum.put(i, auth);
                mapSaying.put(i, wiseSaying);


                System.out.println(i + "번 명언이 등록되었습니다.");
                i++;
            }


            else if(input.equals("목록"))
            {
                System.out.println("번호 / 직기 / 명언");
                System.out.println("-------------------------");

                for(int j= mapNum.size()+1 ; j>0; j--)
                {
                    if(mapNum.get(j)==null)
                    {
                        continue;
                    }
                    System.out.println(j+" / "+ mapNum.get(j) + " / "+ mapSaying.get(j));

                }
            }

            else if(input.substring(0,6).equals("삭제?id="))
            {
                int id = Integer.parseInt(input.substring(6));

                if(mapNum.containsKey(id)){
                    mapNum.remove(id);
                    mapSaying.remove(id);
                    System.out.println(id+"번 명언이 삭제되었습니다.");

                }
                else{
                    System.out.println(id+"번 명언은 존재하지 않습니다.");
                }

            }

            else if(input.substring(0,6).equals("수정?id="))
            {
                int id = Integer.parseInt(input.substring(6));
                if(mapNum.containsKey(id)){
                    System.out.println("명언(기존) : "+mapSaying.get(id));
                    System.out.print("명언 : ");
                    String wiseSaying = sc.nextLine();
                    //mapNum.put(id, mapNum.get(id));
                    //mapSaying.put(mapNum.get(id), wiseSaying);

                    System.out.println("작가(기존) : "+mapNum.get(id));
                    System.out.print("작가 : ");
                    String auth = sc.nextLine();
                    mapNum.put(id, auth);
                    mapSaying.put(id, wiseSaying);
                }
                else
                    System.out.println(id+"번 명언은 존재하지 않습니다.");
            }
            else if(input.equals("종료")){
                return;
            }


        }

    }
}