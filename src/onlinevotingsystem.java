import java.util.Scanner;

class Voter{
    int voterId;
    String name;
    boolean isVoted;

    public Voter(int voterId, String name){
        this.voterId= voterId;
        this.name= name;
        this.isVoted=false;
    }
}
class candidate{
    int candidateId;
    String name;
    int votes;

    public candidate(int candidateId, String name){
        this.candidateId=candidateId;
        this.name= name;
        this.votes= 0;
    }
}






public class onlinevotingsystem {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        Voter[] voters= new Voter[10];
        candidate[] candidates= new candidate[5];
        int voterCount =0;
        // predefined Candidates
        candidates[0]= new candidate(1,"alice");
        candidates[1]= new candidate(2,"bob");
        candidates[2]= new candidate(3,"mike");
        int choice;
        do{
            System.out.println("\n=== Online Vting System ===");
            System.out.println("1. Register Voter.");
            System.out.println("2. view Candidate.");
            System.out.println("3. Cast vote");
            System.out.println("4. View Results.");
            System.out.println("5. Exit.");
            System.out.println("enter your choice: ");

            choice = sc.nextInt();

            switch(choice){
                case 1:
                    System.out.println("enter voter ID: ");
                    int id= sc.nextInt();

                    sc.nextLine();

                    System.out.print("enter the name: ");
                    String name = sc.nextLine();

                    voters[voterCount++]= new Voter(id, name);
                    System.out.println("voter register successfull!");
                    break;

                case 2:
                    System.out.println("\n---Candidate List ------");
                    for(int i=0;i<3;i++){
                        System.out.println("candidate ID:"+candidates[i].candidateId+"."+"candidate Name:"+candidates[i].name);
                    }
                    break;
                case 3:
                    System.out.print("enter voter id: ");
                    int vId= sc.nextInt();

                    Voter currentVoter = null;
                    for(int i=0;i< voterCount; i++) {
                        if (voters[i].voterId == vId) {
                            currentVoter = voters[i];
                            break;
                        }
                    }
                    if(currentVoter==null){
                        System.out.println("voter not found!");
                        break;
                    }

                    if(currentVoter.isVoted){
                        System.out.println("you have already voted!");
                        break;
                    }
                    System.out.println("choose candidate: ");
                    for(int i=0; i<3; i++){
                        System.out.println("Candidate ID:"+candidates[i].candidateId+"."+candidates[i]);
                    }
                    int cId= sc.nextInt();
                    for(int i=0;i<3;i++){
                        if(candidates[i].candidateId==cId){
                            candidates[i].votes++;
                            currentVoter.isVoted= true;
                            System.out.println("vote cast Success fully");
                            break;
                        }
                    }
                    break;
                case 4:
                    System.out.println("\n---Voting Result");
                    for(int i=0;i<3;i++){
                        System.out.println("candidate name:"+ candidates[i].name+"."+candidates[i].votes+"votes");
                    }
                    break;
                case 5:
                    System.out.println("thankyou for using online voting system.");
                    break;
                default:
                    System.out.println("Invalid Choice!");
            }
        }while(choice!=5);
    }
}

