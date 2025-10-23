package quiz;

import java.io.*;//importing files

public class Question{//Start Question class

  //--------------Filds-------------------
  private String category;
  private int questionNum;


  //----------Overriding Constroctor---------------

  public Question(){//Start Overriding Constroctor

    this.category="";
    this.questionNum=0;
    
  }//End Overriding Constroctor


  //----------Overloding constroctor-------------

  public Question(String category, int questionNum){//Start Overloding Constroctor

    this.category=category;
    this.questionNum=questionNum;
  
  }//End Overloding Constroctor


  //----------Getters-----------------------------------

  public String getCategory(){//start get

    return this.category;
    
  }//end get


  public int getQuestionNum(){//start get

    return this.questionNum;
    
  }//end get



  //-----------Setters----------------------

  public void setCategory(String category){//start set


    if(category.equalsIgnoreCase("personality type")||category.equalsIgnoreCase("field of interest")||category.equalsIgnoreCase("Leadership style")){//start if

      this.category=category;
      
    }//End if

    else{//start else

      throw new IllegalArgumentException("Invalid Category!");
      
    }//End else
    
    
  }//end set


  public void setQuestionNum(int questionNum){//start set


    if(questionNum>0){//start if

      this.questionNum=questionNum;
      
    }//end if

    
    else{//start else

      throw new IllegalArgumentException("Invalid Question Number!");
      
    }//End else
    
    
  }//end set


//------------Method to get Personality Type Questions--------------------

 public String readPersonalityTypeQuestion(){//start method

  String line="";
  int countLine=0;

   if(this.category.equalsIgnoreCase("personality type")){//start if

     try{//start try

        FileReader fr = new FileReader("personalityQuestions.txt");
        BufferedReader br = new BufferedReader(fr);

        line = br.readLine();
        while(line != null){//start while
          countLine++;

          if(countLine==this.questionNum){//start if

            return line;
            
          }//end if
            
          line = br.readLine();
          
        }//End while

        br.close();
     }//end try


     catch(IOException e){//start catch

         System.out.println("Cannot read from file");

      }//End catch

      //-----------Return in case file could not be read----
      return "Question not found";

     
   }//end if


   //-------------Else for everthing------------------------

    else{//start else

      return "No Question";
      
    }//End else
  
   

 }//end method




 //---------Method to get field of interest Questions--------------

  public String readFieldOfInterestQuestion(){//start method

    String line="";
    int countLine=0;
    String questionLines="";
    int firstCheck=0;

   if(this.category.equalsIgnoreCase("field of interest")){//start if

     try{//start try

        FileReader fr = new FileReader("fieldQuestions.txt");
        BufferedReader br = new BufferedReader(fr);

        line = br.readLine();
        while(line != null){//start while
          countLine++;

          //-----Reading question 1-------------------
          if(this.questionNum==1){//start if  question 1

            if (countLine>=0&&countLine<=5){//start if
              
              firstCheck++;
              questionLines+=line;
              questionLines+="\n";

              //----------Adding line after main question
              if(firstCheck==1){//start if

                questionLines+="\n";
                
              }//end if
              
              
            }//end if
            
          }//end if question 1


          //-----Reading question 2-------------------
          if(this.questionNum==2){//start if  question 2

            if (countLine>=6&&countLine<=10){//start if
              
              firstCheck++;
              questionLines+=line;
              questionLines+="\n";

              //----------Adding line after main question
              if(firstCheck==1){//start if

                questionLines+="\n";
                
              }//end if
              
              
            }//end if
            
          }//end if question 2


          //-----Reading question 3-------------------
          if(this.questionNum==3){//start if  question 3

            if (countLine>=11&&countLine<=15){//start if
              
              firstCheck++;
              questionLines+=line;
              questionLines+="\n";

              //----------Adding line after main question
              if(firstCheck==1){//start if

                questionLines+="\n";
                
              }//end if
              
              
            }//end if
            
          }//end if question 3


          //-----Reading question 4-------------------
          if(this.questionNum==4){//start if question 4

            if (countLine>=16&&countLine<=20){//start if
              
              firstCheck++;
              questionLines+=line;
              questionLines+="\n";

              //----------Adding line after main question
              if(firstCheck==1){//start if

                questionLines+="\n";
                
              }//end if
              
              
            }//end if
            
          }//end if question 4

          
            
          line = br.readLine();
          
        }//End while

        br.close();
     }//end try


     catch(IOException e){//start catch

         System.out.println("Cannot read from file");

      }//End catch

     
   }//end if


   //-------------Return------------------------

      return questionLines;
    
    
  }//end method


  //--------Method to get Leadership style questions---------------

  public String readLeadershipStyleQuestion(){//start method

    String line="";
    int countLine=0;
    String questionLines="";
    int firstCheck=0;

   if(this.category.equalsIgnoreCase("Leadership style")){//start if

     try{//start try

        FileReader fr = new FileReader("leadershipQuestions.txt");
        BufferedReader br = new BufferedReader(fr);

        line = br.readLine();
        while(line != null){//start while
          countLine++;

          //-----Reading question 1-------------------
          if(this.questionNum==1){//start if  question 1

            if (countLine>=0&&countLine<=5){//start if
              
              firstCheck++;
              questionLines+=line;
              questionLines+="\n";

              //----------Adding line after main question
              if(firstCheck==1){//start if

                questionLines+="\n";
                
              }//end if
              
              
            }//end if
            
          }//end if question 1


          //-----Reading question 2-------------------
          if(this.questionNum==2){//start if  question 2

            if (countLine>=6&&countLine<=10){//start if
              
              firstCheck++;
              questionLines+=line;
              questionLines+="\n";

              //----------Adding line after main question
              if(firstCheck==1){//start if

                questionLines+="\n";
                
              }//end if
              
              
            }//end if
            
          }//end if question 2


          //-----Reading question 3-------------------
          if(this.questionNum==3){//start if  question 3

            if (countLine>=11&&countLine<=15){//start if
              
              firstCheck++;
              questionLines+=line;
              questionLines+="\n";

              //----------Adding line after main question
              if(firstCheck==1){//start if

                questionLines+="\n";
                
              }//end if
              
              
            }//end if
            
          }//end if question 3

          
            
          line = br.readLine();
          
        }//End while

        br.close();
     }//end try


     catch(IOException e){//start catch

         System.out.println("Cannot read from file");

      }//End catch

     
   }//end if


   //-------------Return------------------------

      return questionLines;
    
  }//end method
  

  
}//End Question class