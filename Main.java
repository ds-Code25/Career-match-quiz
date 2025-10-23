import quiz.*;

import java.util.*;
public class Main {
    public static void main(String[] args) {
      Scanner input = new Scanner (System.in);


     

      //--------Valid answer variable-----
      boolean validAnswer=true;
        
      //-----------Personality Type variables-------------
      int ptAnswer1=0;
      int ptAnswer2=0;
      int ptAnswer3=0;
      int ptAnswer4=0;
        
  
      //---------Field of interest variables-----------
      String fiAnswer1="";
      String fiAnswer2="";
      String fiAnswer3="";
      String fiAnswer4="";
      String fiAnswer5="";
      String finalFiAnswer="";
  
      //---------Leadership Style variables-----------
      String lsAnswer1="";
      String lsAnswer2="";
      String lsAnswer3="";
      String finalLsAnswer="";
        
      //-------Play again variable-----------
      String playAgain="";
  
      //------Profile variable-----
      String name="";

      
      do{//for whole program


        //---Welcome message---------------------
        
        System.out.println("-----Welcome to the Career Match Quiz-----");
        System.out.println("\nHello! It's time to start the career match quiz! This quiz will help you narrow down career options and better understand yourself as a person. Let's first find your personality type, after that we'll find your Field of interest and Leadership Style! This way we can see what career's would be the best fit for you and help you understand the strengths that will guide you toward a future of success!!!");
        


        //------Pausing for 1 seconds before moving to name-----
        try{//start try

          Thread.sleep(1000);
        }//end try

        catch(InterruptedException e){//start catch

          System.out.println("System was unable to pause");
          
        }//end catch


        
        

        //-----------------Making an array of type question ---------------
        Question []  personalityTypeQuestion = new Question[4];
  
        //--------------------Assining indexes for personalityTypeQuestion----
        for(int x=0; x<4; x++){//start for
  
          personalityTypeQuestion[x] = new Question();
          
        }//end for
  
  
  
        //-------------------Making an array for personalityTypeResult-------------
        
         Result []  personalityTypeResult = new Result[4];
  
        //--------------------Assining indexes for personalityTypeQuestion---------
        for(int x=0; x<4; x++){//start for
  
          personalityTypeResult[x] = new Result();
          
        }//end for




        

        //------------Making an array for fieldOfInterestQuestion--------------------
        Question []  fieldOfInterestQuestion = new Question[4];

        //--------------------Assining indexes for fieldOfInterestQuestion----
        for(int x=0; x<4; x++){//start for
  
          fieldOfInterestQuestion[x] = new Question();
          
        }//end for



        //------------Making an array for leadershipStyleQuestion--------------------
        Question []  leadershipStyleQuestion = new Question[3];
        
        //--------------------Assining indexes for leadershipStyleQuestion----
        for(int x=0; x<3; x++){//start for
  
          leadershipStyleQuestion[x] = new Question();
          
        }//end for

        


        //----------User is asked for the name-----------------------------------------
        
        do{//start do
          System.out.println("\nEnter Your Name: ");
          name=input.nextLine();
          validAnswer=true;

          if(name.length()<1){//start if

            System.out.println("Error! Must enter at least one character!");
            validAnswer=false;
            
          }//end if

        }while(!validAnswer);//end do



        //------Pausing for 0.5 seconds before moving question 1-----
        try{//start try

          Thread.sleep(500);
        }//end try

        catch(InterruptedException e){//start catch

          System.out.println("System was unable to pause");
          
        }//end catch
  

        //------Inroducting personality type question 1--------
        
        System.out.println("\n-----Find Your Personality Type: Question 1-----\n");
        
        
        //-------Personality Type: Question 1----------------------   
        personalityTypeQuestion[0].setCategory("personality type");
        personalityTypeQuestion[0].setQuestionNum(1);
  
  
        //-------Error checking: Question 1--------------------------------------
        do{//start do while 
  
          try{//start try
            
            System.out.println("Do you feel (1 or 2):\n"+personalityTypeQuestion[0].readPersonalityTypeQuestion()+"\n\n1. Energized\n2. Drained ");
            ptAnswer1 = input.nextInt();
  
            validAnswer = true;
  
  
            if(ptAnswer1==1 || ptAnswer1==2){//start if
  
              validAnswer = true;
              
            }//end if
  
            else{//start else
  
              validAnswer = false;
              System.out.println("-------Error! Must enter 1 or 2------\n");
              
            }//end else
  
            }//end try
  
          catch(InputMismatchException e){//start catch 
  
            System.out.println("-------Error! Must enter an integer value (1 or 2)------\n");
            validAnswer = false;
            input.nextLine(); 
            
          }//end catch
  
          
        }while(!validAnswer);
          
        //------------Result for Personality Type: Question 1---------
        personalityTypeResult[0].setQuestion(personalityTypeQuestion[0]);
        personalityTypeResult[0].setAnswer(ptAnswer1);
        
        //---Putting result into method PersonalityTypeResult()--------
        personalityTypeResult[0].PersonalityTypeResult();



        //------Pausing for 0.5 seconds before moving question 2-----
        try{//start try

          Thread.sleep(500);
        }//end try

        catch(InterruptedException e){//start catch

          System.out.println("System was unable to pause");
          
        }//end catch
  
        //-------Personality Type: Question 2----------------------
        personalityTypeQuestion[1].setCategory("personality type"); 
        personalityTypeQuestion[1].setQuestionNum(2);

        //------Inroducting personality type question 2--------
        
        System.out.println("\n-----Find Your Personality Type: Question 2-----\n");
  
        
        //-----Error checking: Question 2----------------------------
  
        do{//start do while
  
          try{//start try
          
            System.out.println("Do you prefer (1 or 2):\n"+personalityTypeQuestion[1].readPersonalityTypeQuestion()+"\n\n1. Facts\n2. Possibilities");
            ptAnswer2 = input.nextInt();
  
            validAnswer = true;
  
  
            if(ptAnswer2==1 || ptAnswer2==2){//start if
  
              validAnswer = true;
              
            }//end if
  
            else{//start else
  
              validAnswer = false;
              System.out.println("-------Error! Must enter 1 or 2------\n");
              
            }//end else
  
            }//end try
  
          catch(InputMismatchException e){//start catch 
  
            System.out.println("-------Error! Must enter an integer value (1 or 2)------\n");
            validAnswer = false;
            input.nextLine(); 
            
          }//end catch
  
          }while(!validAnswer);//end do while
        
        
        //------------Result for Personality Type: Question 2---------
        personalityTypeResult[1].setQuestion(personalityTypeQuestion[1]);
        personalityTypeResult[1].setAnswer(ptAnswer2);
        
        //---Putting result into method PersonalityTypeResult
        personalityTypeResult[1].PersonalityTypeResult();




        //------Pausing for 0.5 seconds before moving question 3-----
        try{//start try

          Thread.sleep(500);
        }//end try

        catch(InterruptedException e){//start catch

          System.out.println("System was unable to pause");
          
        }//end catch
        
        //-------Personality Type: Question 3----------------------
        personalityTypeQuestion[2].setCategory("personality type"); 
        personalityTypeQuestion[2].setQuestionNum(3);

        //------Inroducting personality type question 3--------
        
        System.out.println("\n-----Find Your Personality Type: Question 3-----\n");
  
        
        //----Error checking: Question 3-----------------------
        do{//start do while
  
          try{//start try
          
            System.out.println("In group settings, are you more likely to (1 or 2):\n"+personalityTypeQuestion[2].readPersonalityTypeQuestion()+"\n\n1. Challenge ideas\n2. Avoid confrontation");
        ptAnswer3 = input.nextInt();
  
            validAnswer = true;
  
  
            if(ptAnswer3==1 || ptAnswer3==2){//start if
  
              validAnswer = true;
              
            }//end if
  
            else{//start else
  
              validAnswer = false;
              System.out.println("-------Error! Must enter 1 or 2------\n");
              
            }//end else
  
            }//end try
  
          catch(InputMismatchException e){//start catch 
  
            System.out.println("-------Error! Must enter an integer value (1 or 2)------\n");
            validAnswer = false;
            input.nextLine(); 
            
          }//end catch
  
          }while(!validAnswer);//end do while
        
        
        
        //------------Result for Personality Type: Question 3---------
        personalityTypeResult[2].setQuestion(personalityTypeQuestion[2]);
        personalityTypeResult[2].setAnswer(ptAnswer3);
        
        //---Putting result into method PersonalityTypeResult
        personalityTypeResult[2].PersonalityTypeResult();


        //------Pausing for 0.5 seconds before moving question 4-----
        try{//start try

          Thread.sleep(500);
        }//end try

        catch(InterruptedException e){//start catch

          System.out.println("System was unable to pause");
          
        }//end catch
        
        //-------Personality Type: Question 4----------------------
        personalityTypeQuestion[3].setCategory("personality type"); 
        personalityTypeQuestion[3].setQuestionNum(4);

        //------Inroducting personality type question 4--------
        
        System.out.println("\n-----Find Your Personality Type: Question 4-----\n");
  
        
        //-------Error checking: Question 4--------------
        do{//start do while
  
          try{//start try
          
            System.out.println("When working on a project, do you (1 or 2):\n"+personalityTypeQuestion[3].readPersonalityTypeQuestion()+"\n\n1.Clear plan\n2. More spontaneous");
        ptAnswer4 = input.nextInt();
  
            validAnswer = true;
  
  
            if(ptAnswer4==1 || ptAnswer4==2){//start if
  
              validAnswer = true;
              
            }//end if
  
            else{//start else
  
              validAnswer = false;
              System.out.println("-------Error! Must enter 1 or 2------\n");
              
            }//end else
  
            }//end try
  
          catch(InputMismatchException e){//start catch 
  
            System.out.println("-------Error! Must enter an integer value (1 or 2)------\n");
            validAnswer = false;
            input.nextLine(); 
            
          }//end catch
  
          }while(!validAnswer);//end do while
        
        
        //------------Result for Personality Type: Question 4---------
        personalityTypeResult[3].setQuestion(personalityTypeQuestion[3]);
        personalityTypeResult[3].setAnswer(ptAnswer4);
        
        //---Putting result into method PersonalityTypeResult
        personalityTypeResult[3].PersonalityTypeResult();



        //------Pausing for 0.5 seconds before moving onto personality type output-----
        try{//start try

          Thread.sleep(500);
        }//end try

        catch(InterruptedException e){//start catch

          System.out.println("System was unable to pause");
          
        }//end catch
        
        
        //------------------Testing if personality type was calculated----------

        System.out.println("\n-------------------Personality Type Results-------------------------");
        
        System.out.println("\nYour Personality Type Is: "+Result.getPersonalityType());
  
        //--------Testing output of personality type description
        System.out.println("\nDescription: "+Result.personalityTypeDescription()+"\n");


        
        //------Pausing for 1 seconds before moving onto Field of interest Question 1-----
        try{//start try

          Thread.sleep(1000);
        }//end try

        catch(InterruptedException e){//start catch

          System.out.println("System was unable to pause");
          
        }//end catch





        //------Inroducting Field of interest Question 1--------
        
        System.out.println("\n-----Find Your Field of interest: Question 1-----\n");

        //-------------Field of interest Question 1-------------------------------

        fieldOfInterestQuestion[0].setCategory("field of interest"); 
        fieldOfInterestQuestion[0].setQuestionNum(1);

        //-------Error checking: Question 1--------------

        do{//start do
            
          System.out.println(fieldOfInterestQuestion[0].readFieldOfInterestQuestion());
          System.out.print("Enter (A,B,C,or D): ");
          fiAnswer1 = input.next();
          validAnswer=true;


          if(fiAnswer1.equalsIgnoreCase("A")||fiAnswer1.equalsIgnoreCase("B")||fiAnswer1.equalsIgnoreCase("C")||fiAnswer1.equalsIgnoreCase("D")){//start if matches

             validAnswer=true;

              
          }//end if matches
            
          else{//start else

            System.out.println("-------Error! Must enter A, B, C, or D------\n");
            validAnswer=false;
            input.nextLine();
              
          }//end else


          
        }while(!validAnswer);//end do



        //------Pausing for 0.5 seconds before moving onto Field of interest Question 2-----
        try{//start try

          Thread.sleep(500);
        }//end try

        catch(InterruptedException e){//start catch

          System.out.println("System was unable to pause");
          
        }//end catch
        

        //------Inroducting Field of interest Question 2--------
        
        System.out.println("\n-----Find Your Field of interest: Question 2-----\n");
        
        //-------------Field of interest Question 2-------------------------------

        fieldOfInterestQuestion[1].setCategory("field of interest"); 
        fieldOfInterestQuestion[1].setQuestionNum(2);
            


        //-------Error checking: Question 2--------------

        do{//start do
            
          System.out.println(fieldOfInterestQuestion[1].readFieldOfInterestQuestion());
          System.out.print("Enter (A,B,C,or D): ");
          fiAnswer2 = input.next();
          validAnswer=true;


          if(fiAnswer2.equalsIgnoreCase("A")||fiAnswer2.equalsIgnoreCase("B")||fiAnswer2.equalsIgnoreCase("C")||fiAnswer2.equalsIgnoreCase("D")){//start if matches

             validAnswer=true;

              
          }//end if matches
            
          else{//start else

            System.out.println("-------Error! Must enter A, B, C, or D------\n");
            validAnswer=false;
            input.nextLine();
              
          }//end else

          
        }while(!validAnswer);//end do



        //------Pausing for 0.5 seconds before moving onto Field of interest Question 3-----
        try{//start try

          Thread.sleep(500);
        }//end try

        catch(InterruptedException e){//start catch

          System.out.println("System was unable to pause");
          
        }//end catch

        //------Inroducting Field of interest Question 3--------
        
        System.out.println("\n-----Find Your Field of interest: Question 3-----\n");

        //-------------Field of interest Question 3-------------------------------

        fieldOfInterestQuestion[2].setCategory("field of interest"); 
        fieldOfInterestQuestion[2].setQuestionNum(3);


        //-------Error checking: Question 3--------------

        do{//start do
            
          System.out.println(fieldOfInterestQuestion[2].readFieldOfInterestQuestion());
          System.out.print("Enter (A,B,C,or D): ");
          fiAnswer3 = input.next();
          validAnswer=true;


          if(fiAnswer3.equalsIgnoreCase("A")||fiAnswer3.equalsIgnoreCase("B")||fiAnswer3.equalsIgnoreCase("C")||fiAnswer3.equalsIgnoreCase("D")){//start if matches

             validAnswer=true;

              
          }//end if matches
            
          else{//start else

            System.out.println("-------Error! Must enter A, B, C, or D------\n");
            validAnswer=false;
            input.nextLine();
              
          }//end else

          
        }while(!validAnswer);//end do


        //------Pausing for 0.5 seconds before moving onto Field of interest Question 4-----
        try{//start try

          Thread.sleep(500);
        }//end try

        catch(InterruptedException e){//start catch

          System.out.println("System was unable to pause");
          
        }//end catch

        
        //------Inroducting Field of interest Question 4--------
        
        System.out.println("\n-----Find Your Field of interest: Question 4-----\n");

        //-------------Field of interest Question 4-------------------------------

        fieldOfInterestQuestion[3].setCategory("field of interest"); 
        fieldOfInterestQuestion[3].setQuestionNum(4);


        //-------Error checking: Question 4--------------

        do{//start do
            
          System.out.println(fieldOfInterestQuestion[3].readFieldOfInterestQuestion());
          System.out.print("Enter (A,B,C,or D): ");
          fiAnswer4 = input.next();
          validAnswer=true;


          if(fiAnswer4.equalsIgnoreCase("A")||fiAnswer4.equalsIgnoreCase("B")||fiAnswer4.equalsIgnoreCase("C")||fiAnswer4.equalsIgnoreCase("D")){//start if matches

             validAnswer=true;

              
          }//end if matches
            
          else{//start else

            System.out.println("-------Error! Must enter A, B, C, or D------\n");
            validAnswer=false;
            input.nextLine();
              
          }//end else

        }while(!validAnswer);//end do


        //---Putting all feild of interest answer into one String-----------

        finalFiAnswer=fiAnswer1+fiAnswer2+fiAnswer3+fiAnswer4;
        finalFiAnswer=finalFiAnswer.toUpperCase();



        //------Pausing for 0.5 seconds before moving onto Feild of interest output-----
        try{//start try

          Thread.sleep(500);
        }//end try

        catch(InterruptedException e){//start catch

          System.out.println("System was unable to pause");
          
        }//end catch

        //----Getting Feild of interest Result-------------------
        System.out.println("\n-------------------Feild Of Interest Results-------------------------");
        System.out.println("\nYour Feild Of Interest Is: "+Result.fieldOfInterestResult(finalFiAnswer));

        //--------Testing output of Feild of interes description
        System.out.println("\nDescription: "+Result.fieldOfInterestDescription()+"\n");





        //------Pausing for 1 seconds before moving onto Leadership Style Question 1-----
        try{//start try

          Thread.sleep(1000);
        }//end try

        catch(InterruptedException e){//start catch

          System.out.println("System was unable to pause");
          
        }//end catch

        //------Inroducting Leadership Style Question 1--------
        
        System.out.println("\n-----Leadership Style: Question 1-----\n");

         //-------------Leadership Style Question 1-------------------------------

        leadershipStyleQuestion[0].setCategory("Leadership Style"); 
        leadershipStyleQuestion[0].setQuestionNum(1);

        

        //-------Error checking: Question 1--------------

        do{//start do
            
          System.out.println(leadershipStyleQuestion[0].readLeadershipStyleQuestion());
          System.out.print("Enter (A,B,C,or D): ");
          lsAnswer1 = input.next();
          validAnswer=true;


          if(lsAnswer1.equalsIgnoreCase("A")||lsAnswer1.equalsIgnoreCase("B")||lsAnswer1.equalsIgnoreCase("C")||lsAnswer1.equalsIgnoreCase("D")){//start if matches

             validAnswer=true;

              
          }//end if matches
            
          else{//start else

            System.out.println("-------Error! Must enter A, B, C, or D------\n");
            validAnswer=false;
            input.nextLine();
              
          }//end else
        }while(!validAnswer);//end do while




        //------Pausing for 0.5 seconds before moving onto Leadership Style Question 2-----
        try{//start try

          Thread.sleep(500);
        }//end try

        catch(InterruptedException e){//start catch

          System.out.println("System was unable to pause");
          
        }//end catch


        //------Inroducting Leadership Style Question 2--------
        
        System.out.println("\n-----Leadership Style: Question 2-----\n");

        //-------------Leadership Style Question 2-------------------------------

        leadershipStyleQuestion[1].setCategory("Leadership Style"); 
        leadershipStyleQuestion[1].setQuestionNum(2);


        //-------Error checking: Question 2--------------

        do{//start do
            
          System.out.println(leadershipStyleQuestion[1].readLeadershipStyleQuestion());
          System.out.print("Enter (A,B,C,or D): ");
          lsAnswer2 = input.next();
          validAnswer=true;


          if(lsAnswer2.equalsIgnoreCase("A")||lsAnswer2.equalsIgnoreCase("B")||lsAnswer2.equalsIgnoreCase("C")||lsAnswer2.equalsIgnoreCase("D")){//start if matches

             validAnswer=true;

              
          }//end if matches
            
          else{//start else

            System.out.println("-------Error! Must enter A, B, C, or D------\n");
            validAnswer=false;
            input.nextLine();
              
          }//end else
        }while(!validAnswer);//end do while

        


        //------Pausing for 0.5 seconds before moving onto Leadership Style Question 3-----
        try{//start try

          Thread.sleep(500);
        }//end try

        catch(InterruptedException e){//start catch

          System.out.println("System was unable to pause");
          
        }//end catch
        

        //------Inroducting Leadership Style Question 3--------
        
        System.out.println("\n-----Leadership Style: Question 3-----\n");
        //-------------Leadership Style Question 3-------------------------------

        leadershipStyleQuestion[2].setCategory("Leadership Style"); 
        leadershipStyleQuestion[2].setQuestionNum(3);

        //-------Error checking: Question 3--------------

        do{//start do
            
          System.out.println(leadershipStyleQuestion[2].readLeadershipStyleQuestion());
          System.out.print("Enter (A,B,C,or D): ");
          lsAnswer3 = input.next();
          validAnswer=true;


          if(lsAnswer3.equalsIgnoreCase("A")||lsAnswer3.equalsIgnoreCase("B")||lsAnswer3.equalsIgnoreCase("C")||lsAnswer3.equalsIgnoreCase("D")){//start if matches

             validAnswer=true;

              
          }//end if matches
            
          else{//start else

            System.out.println("-------Error! Must enter A, B, C, or D------\n");
            validAnswer=false;
            input.nextLine();
              
          }//end else
        }while(!validAnswer);//end do while

        //---Putting all Leadership Style answers into one String-----------

        finalLsAnswer=lsAnswer1+lsAnswer2+lsAnswer3;
        finalLsAnswer=finalLsAnswer.toUpperCase();




        //------Pausing for 0.5 seconds before moving onto Leadership Style Output-----
        try{//start try

          Thread.sleep(500);
        }//end try

        catch(InterruptedException e){//start catch

          System.out.println("System was unable to pause");
          
        }//end catch

        

        //----Getting Leadership Style Result-------------------
        System.out.println("\n-------------------Leadership Style Results-------------------------");
        System.out.println("\nYour Leadership Style Is: "+Result.leadershipStyleResult(finalLsAnswer));

        //--------Testing output of Leadership style description
        System.out.println("\nDescription: "+Result.leadershipStyleDescription()+"\n");





        //------Pausing for 1 seconds before moving onto Profile Output-----
        try{//start try

          Thread.sleep(1000);
        }//end try

        catch(InterruptedException e){//start catch

          System.out.println("System was unable to pause");
          
        }//end catch

        //-------Testing profile--------------------------------------
        System.out.println("\n\n\n\n-----------------------------------Profile Results----------------------------------------------");

        Profile userProfile = new Profile();
        userProfile.setName(name);
        
        Profile.identifyPersonalityGroup();
        Profile.identifyLeadershipGroup();
        Profile.matchCareer();

        System.out.println("User Name: "+userProfile.getName()+Profile.generateProfile());

        
        



        

        
        //--------Aking user if they would like to play again--------
  
        do{//start do
          validAnswer=true;
          System.out.println("\nWould you like to play again? (Yes/No): ");
          playAgain = input.next();
          input.nextLine();
          

          if(!playAgain.equalsIgnoreCase("Yes")&&!playAgain.equalsIgnoreCase("No")){//start if

            System.out.print("\nError! Must enter Yes or No!");
            validAnswer=false;
            
          }//end if

        }while(!validAnswer);//end do


      }while(playAgain.equalsIgnoreCase("Yes"));//End do for whole program



      



      
    }//END
}//END Main