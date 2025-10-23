package quiz;


import java.io.*;//importing files
public class Result{//Start class

//--------Filds----------------------

  private Question question;
  private int answer;
  private static String personalityType="";
  private static String fieldOfInterest="";
  private static String leadershipStyle="";
  

//------Overriding Constroctor-------------


  public Result(){//Start Overriding

    this.question=new Question();
    this.answer=0;
    
  }//End Overriding

//------------Overloding Constroctor-------------

  public Result(Question question, int answer){//start Overloding

    this.question=question;
    this.answer=answer;
  
  }//End Overloding

//----------Getters---------------------------------------------

  public Question getQuestion(){//start get

    return this.question;
    
  }//end get


  public int getAnswer(){//Start get

    return this.answer;

  }//End get

   public static String getPersonalityType(){//Start get

    return personalityType;

  }//End get

  public static String getFieldOfInterest(){//Start get

    return fieldOfInterest;

  }//End get

  public static String getLeadershipStyle(){//Start get

    return leadershipStyle;

  }//End get

  

    

  


//-----------Setters-----------------------------

  public void setQuestion(Question question){//Start set

    this.question=question;
    
  }//End set

  public void setAnswer(int answer){//Start set


    if(answer>0){//Start if

      this.answer=answer;
      
    }//End if

    else{//start else

      throw new IllegalArgumentException("Invalid Answer!");
      
    }//End else
   
    
  }//End set

  public static void setPersonalityType(String p){//Start set

    personalityType=p;
    
  }//End set

  public static void setFieldOfInterest(String f){//Start set

    fieldOfInterest=f;
    
  }//End set

  public static void setLeadershipStyle(String l){//Start set

    leadershipStyle=l;
    
  }//End set

   

    
    
  
  
  //---------------Instance method to get Personality type-------------

  public void PersonalityTypeResult(){//Start method



     //--Variable for reading from file---------
    String line="";
    int countLine=0;


    
    //----------First letter in personality type----------------------------
    if (this.question.getQuestionNum()==1 && this.question.getCategory().equalsIgnoreCase("personality type")){//start if
   
      
       try{//start try

        FileReader fr = new FileReader("PersonalityType.txt");
        BufferedReader br = new BufferedReader(fr);

        line = br.readLine();
        while(line != null){//start while
          countLine++;

          //------------Options of letter types---------------------
          if(this.answer==1 && countLine==1){//start if
            
            personalityType=line;
            
            
          }//end if

          else if(this.answer==2 && countLine==2){//start if

            personalityType=line;
           
            
          }//end if
            
          line = br.readLine();
          
        }//End while

        br.close();
     }//end try


     catch(IOException e){//start catch

         System.out.println("Cannot read from file");

      }//End catch
      
    }//End if



    //-----------Second Letter in personality type-------------------

    if (this.question.getQuestionNum()==2 && this.question.getCategory().equalsIgnoreCase("personality type")){//start if

      
       try{//start try

        FileReader fr = new FileReader("PersonalityType.txt");
        BufferedReader br = new BufferedReader(fr);

        line = br.readLine();
        while(line != null){//start while
          countLine++;

          //------------options of letter types---------------------
          if(this.answer==1 && countLine==3){//start if

           personalityType+=line;
            
            
          }//end if

          else if(this.answer==2 && countLine==4){//start if

            personalityType+=line;
            
          }//end if
            
          line = br.readLine();
          
        }//End while

        br.close();
     }//end try


     catch(IOException e){//start catch

         System.out.println("Cannot read from file");

      }//End catch
      
    }//End if



    //-----------Therd Letter in personality type-------------------

    if (this.question.getQuestionNum()==3 && this.question.getCategory().equalsIgnoreCase("personality type")){//start if

      
       try{//start try

        FileReader fr = new FileReader("PersonalityType.txt");
        BufferedReader br = new BufferedReader(fr);

        line = br.readLine();
        while(line != null){//start while
          countLine++;

          //------------options of letter types---------------------
          if(this.answer==1 && countLine==5){//start if

            personalityType+=line;
            
            
            
          }//end if

          else if(this.answer==2 && countLine==6){//start if

            personalityType+=line;
            
            
          }//end if
            
          line = br.readLine();
          
        }//End while

        br.close();
     }//end try


     catch(IOException e){//start catch

         System.out.println("Cannot read from file");

      }//End catch
      
    }//End if
    

    //-----------Fourth Letter in personality type-------------------

    if (this.question.getQuestionNum()==4 && this.question.getCategory().equalsIgnoreCase("personality type")){//start if

      
       try{//start try

        FileReader fr = new FileReader("PersonalityType.txt");
        BufferedReader br = new BufferedReader(fr);

        line = br.readLine();
        while(line != null){//start while
          countLine++;

          //------------options of letter types---------------------
          if(this.answer==1 && countLine==7){//start if

            personalityType+=line;
            
            
            
          }//end if

          else if(this.answer==2 && countLine==8){//start if

            personalityType+=line;
            
          }//end if
            
          line = br.readLine();
          
        }//End while

        br.close();
     }//end try


     catch(IOException e){//start catch

         System.out.println("Cannot read from file");

      }//End catch
      
    }//End if




  }//End method

 //---------Method that tells user Their Personality type and description---


  public static String personalityTypeDescription (){//Start method

    //INTJ Description
    if(personalityType.equalsIgnoreCase("INTJ")){//start if

      return("People with the INTJ personality type (Architects) are intellectually curious individuals with a deep-seated thirst for knowledge. INTJs tend to value creative ingenuity, straightforward rationality, and self-improvement. They consistently work toward enhancing intellectual abilities and are often driven by an intense desire to master any and every topic that piques their interest.");
      
    }//end if
    

    //INTP Description
    if(personalityType.equalsIgnoreCase("INTP")){//start if

      return("People with the INTP personality type (Logicians) pride themselves on their unique perspective and vigorous intellect. They can't help but puzzle over the mysteries of the universe - which may explain why some of the most influential philosophers and scientists of all time have been INTPs. People with this personality type tend to prefer solitude, as they can easily become immersed in their thoughts when they are left to their own devices. They are also incredibly creative and inventive, and they are not afraid to express their novel ways of thinking or to stand out from the crowd.");
      
    }//end if


    //ENTJ Description
    if(personalityType.equalsIgnoreCase("ENTJ")){//start if

      return("People with the ENTJ personality type (Commanders) are natural-born leaders. Embodying the gifts of charisma and confidence, ENTJs project authority in a way that draws crowds together behind a common goal. However, these personalities are also characterized by an often ruthless level of rationality, using their drive, determination, and sharp mind to achieve whatever objectives they've set for themselves. Their intensity might sometimes rub people the wrong way, but ultimately, ENTJs take pride in both their work ethic and their impressive level of self-discipline.");
      
    }//end if


    //ENTP Description
    if(personalityType.equalsIgnoreCase("ENTP")){//start if

      return("Quick-witted and audacious, people with the ENTP personality type (Debaters) aren't afraid to disagree with the status quo. In fact, they're not afraid to disagree with pretty much anything or anyone. Few things light up these personalities more than a bit of verbal sparring - and if the conversation veers into controversial terrain, so much the better. It would be a mistake, though, to think of ENTPs as disagreeable or mean-spirited. They simply have an offbeat, contrarian idea of fun - one that usually involves a healthy dose of spirited debate.");
      
    }//end if


    //INFJ Description
    if(personalityType.equalsIgnoreCase("INFJ")){//start if

      return("Idealistic and principled, people with the INFJ personality type (Advocates) aren't content to coast through life - they want to stand up and make a difference. For these compassionate personalities, success doesn't come from money or status but from seeking fulfillment, helping others, and being a force for good in the world. Conscientious to the core, they move through life with a clear sense of their values, and they aim to never lose sight of what truly matters - not according to other people or society at large but according to their own wisdom and intuition.");
      
    }//end if


    //INFP Description
    if(personalityType.equalsIgnoreCase("INFP")){//start if

      return("Although they may seem quiet or unassuming, people with the INFP personality type (Mediators) have vibrant, passionate inner lives. Creative and imaginative, they happily lose themselves in daydreams, inventing all sorts of stories and conversations in their mind. INFPs are known for their sensitivity - these personalities can have profound emotional responses to music, art, nature, and the people around them. They are known to be extremely sentimental and nostalgic, often holding onto special keepsakes and memorabilia that brighten their days and fill their heart with joy.");
      
    }//end if


    //ENFJ Description
    if(personalityType.equalsIgnoreCase("ENFJ")){//start if

      return("People with the ENFJ personality type (Protagonists) feel called to serve a greater purpose in life. Thoughtful and idealistic, ENFJs strive to have a positive impact on other people and the world around them. These personalities rarely shy away from an opportunity to do the right thing, even when doing so is far from easy. Few things bring people with the ENFJ personality type a deeper sense of joy and fulfillment than guiding friends and loved ones to grow into their best selves.");
      
    }//end if


    //ENFP Description
    if(personalityType.equalsIgnoreCase("ENFP")){//start if

      return("People with the ENFP personality type (Campaigners) are true free spirits – outgoing, openhearted, and open-minded. With their lively, upbeat approach to life, ENFPs stand out in any crowd. But even though they can be the life of the party, they don't just care about having a good time. These personalities have profound depths that are fueled by their intense desire for meaningful, emotional connections with others.");
      
    }//end if


    //ISTJ Description
    if(personalityType.equalsIgnoreCase("ISTJ")){//start if

      return("People with the ISTJ personality type (Logisticians) mean what they say and say what they mean, and when they commit to doing something, they make sure to follow through. With their responsible and dependable nature, it might not be so surprising that ISTJ personalities also tend to have a deep respect for structure and tradition. They are often drawn to organizations, workplaces, and educational settings that offer clear hierarchies and expectations.");
      
    }//end if


    //ISFJ Description
    if(personalityType.equalsIgnoreCase("ISFJ")){//start if

      return("In their unassuming, understated way, people with the ISFJ personality type (Defenders) help make the world go round. Hardworking and devoted, these personalities feel a deep sense of responsibility to those around them. ISFJs can be counted on to meet deadlines, remember birthdays and special occasions, uphold traditions, and shower their loved ones with gestures of care and support. But they rarely demand recognition for all that they do, preferring instead to operate behind the scenes. These personalities are truly more than the sum of their parts, and their varied strengths shine in even the most ordinary aspects of their daily lives.");
      
    }//end if


    //ESTJ Description
    if(personalityType.equalsIgnoreCase("ESTJ")){//start if

      return("People with the ESTJ personality type (Executives) are representatives of tradition and order, utilizing their understanding of what is right, wrong, and socially acceptable to bring families and communities together. Embracing the values of honesty and dedication, ESTJs are valued for their mentorship mindset and their ability to create and follow through on plans in a diligent and efficient manner. They will happily lead the way on difficult paths, and they won't give up when things become stressful.");
      
    }//end if


    //ESFJ Description
    if(personalityType.equalsIgnoreCase("ESFJ")){//start if

      return("For people with the ESFJ personality type (Consuls), life is sweetest when it's shared with others. These social individuals form the bedrock of many communities, opening their homes - and their hearts - to friends, loved ones, and neighbors.This doesn't mean that they are saints or that they like everyone. In fact, they are much more likely to form close bonds with people who share their same values and opinions. Generous and reliable, they often take it upon themselves - in ways both large and small - to hold their families and their communities together.");
      
    }//end if


    //ISTP Description
    if(personalityType.equalsIgnoreCase("ISTP")){//start if

      return("People with the ISTP personality type (Virtuosos) love to explore with their hands and their eyes, touching and examining the world around them with an impressive diligence, a casual curiosity, and a healthy dose of skepticism. They are natural makers, moving from project to project, building the useful and the superfluous for the fun of it and learning from their environment as they go. They find no greater joy than in getting their hands dirty pulling things apart and putting them back together, leaving them just a little bit better than they were before.");
      
    }//end if


    //ISFP Description
    if(personalityType.equalsIgnoreCase("ISFP")){//start if

      return("People with the ISFP personality type (Adventurers) are true artists - although not necessarily in the conventional sense. For these types, life itself is a canvas for self-expression. From what they wear to how they spend their free time, they act in ways that vividly reflect who they are as unique individuals. With their exploratory spirit and their ability to find joy in everyday life, ISFPs can be among the most interesting people you'll ever meet. Unassuming and humble, ISFPs tend to see themselves as \"just doing their own thing\", so they may not even realize how remarkable they really are.");
      
    }//end if


    //ESTP Description
    if(personalityType.equalsIgnoreCase("ESTP")){//start if

      return("People with the ESTP personality type (Entrepreneurs) are vibrant individuals brimming with an enthusiastic and spontaneous energy. They tend to be on the competitive side, often assuming that a competitive mindset is a necessity in order to achieve success in life. With their driven, action-oriented attitudes, they rarely waste time thinking about the past. In fact, they excel at keeping their attention rooted in their present – so much so that they rarely find themselves fixated on the time throughout the day.");
      
    }//end if


    //ESFP Description
    if(personalityType.equalsIgnoreCase("ESFP")){//start if

      return("If anyone is to be found spontaneously breaking into song and dance, it is people with the ESFP personality type (Entertainers). They get caught up in the excitement of the moment and want everyone else to feel that way too. No other type is as generous with their time and energy when it comes to encouraging others, and no other type does it with such irresistible style.");
      
    }//end if


    //Defolt return
    else{//start else

      return("Error!");
      
    }//end else

    
  }//End Method



//------------Method to find feild of interest-----------------
  
public static String fieldOfInterestResult(String answer){//start method

  //Variables to count answers 
  int countA=0;
  int countB=0;
  int countC=0;
  int countD=0;

  char holder;

  int countMax=0;

  //--For loops that runs though each character in the answer
  for(int x=0; x<4;x++){//start for
    holder=answer.charAt(x);

    //Adding to each answer counter
    if(holder=='A'){//start if A

      countA++;
    }//end if A

    if(holder=='B'){//start if B

      countB++;
    }//End B

    if(holder=='C'){//start if C

      countC++;
    }//End C

    if(holder=='D'){//start if D

      countD++;
    }//End D
    
  }//end for


//-----Finding out which feild has the maxemum count--------------

  countMax=countA;
  

  if(countB>countMax){//start if Max is B

    countMax=countB;
    
  }//end if Max is B
  

  if(countC>countMax){//start if Max is C

    countMax=countC;
    
  }//end if Max is C


  if(countD>countMax){//start if Max is D

    countMax=countD;
    
  }//end if Max is D


//----Assining an answer even is there is a Tie (with A as highest priority and D as lowest) -------

  if(countA==countMax){//start if feild is STEM

    fieldOfInterest="STEM";
    
  }//end if feild is STEM
  
  
  else if(countB==countMax){//start else if feild is Creative Arts, Media, Design

    fieldOfInterest="Creative Arts, Media, Design";
    
  }//end else if feild is Creative Arts, Media, Design
  


  else if(countC==countMax){//start else if feild is Healthcare, Social Services, Education

    fieldOfInterest="Healthcare, Social Services, Education";
    
  }//end else if feild is Healthcare, Social Services, Education


  //-------Feild is Business----------------
  else if(countD==countMax){//start else if feild is Law, Politics, Business

    fieldOfInterest="Law, Politics, Business";
    
  }//end else if feild is Law, Politics, Business


//-----------Returning feild of interest--------------

  return fieldOfInterest;
  
  
}//end method
  

//---------Method that tells the description of their feild of interest-----

  public static String fieldOfInterestDescription(){//start method

    if (fieldOfInterest.equalsIgnoreCase("STEM")){//start if

      return ("This field focuses on solving problems, advancing knowledge, and creating innovative solutions using science, technology, engineering principles, and mathematical analysis. Careers in STEM often involve research, technical expertise, and logical problem-solving.");
      
    }//end if

    
    if (fieldOfInterest.equalsIgnoreCase("Creative Arts, Media, Design")){//start if

      return ("This field emphasizes self-expression, innovation, and the creation of visual, auditory, or written works. It includes everything from traditional fine arts to digital media and design. Professionals in this field often communicate ideas, evoke emotions, or tell stories through their work.");
      
    }//end if


    if (fieldOfInterest.equalsIgnoreCase("Healthcare, Social Services, Education")){//start if

      return ("This field is centered around improving the well-being of individuals and communities. It includes roles that provide medical care, emotional support, or educational services to foster growth and health. Professionals often work closely with people to make a direct, positive impact.");
    }//end if


      if (fieldOfInterest.equalsIgnoreCase("Law, Politics, Business")){//start if

      return ("This field focuses on governance, leadership, and organizational strategy. Professionals work to develop policies, enforce laws, manage resources, and influence societal structures. It's ideal for those interested in leadership, advocacy, and strategic thinking.");
      
    }//end if

    //---Defolt return-----------
    else{//start else 

        return("No description");
    }//end else 
    
  }//end method


  //------------Method to find Leadership style-----------------

  public static String leadershipStyleResult(String answer){//start method

      //Variables to count answers 
  int countA=0;
  int countB=0;
  int countC=0;
  int countD=0;

  char holder;

  //--For loops that runs though each character in the answer
  for(int x=0; x<3;x++){//start for
    holder=answer.charAt(x);

    //adding count to each count variable
    if(holder=='A'){//start if A

      countA++;
    }//end if A

    if(holder=='B'){//start if B

      countB++;
    }//End B

    if(holder=='C'){//start if C

      countC++;
    }//End C

    if(holder=='D'){//start if D

      countD++;
    }//End D
    
  }//end for


//----Giving leadership style an answer even if there is a tie (with A as highest default and D as lowest) -------

  if(countA>=countB && countA>=countC && countA>= countD){//start if Transformational Leadership.

    leadershipStyle="Transformational Leadership";
    
  }//end if Transformational Leadership.
  
  
  else if(countB>=countC && countB>=countD){//start else if Democratic Leadership

    leadershipStyle="Democratic Leadership";
    
  }//end else if Democratic Leadership
  


  else if(countC>=countD){//start else if Servant Leadership

    leadershipStyle="Servant Leadership";
    
  }//end else if Servant Leadership


  
  else {//start else if Situational Leadership

    leadershipStyle="Situational Leadership";
    
  }//end else if feild is Situational Leadership


//-----------Returning leadership Style--------------

  return leadershipStyle;
    
  }//end method




  

//---------Method that tells the description of their Leadership style-----

  public static String leadershipStyleDescription(){//start method

    if (leadershipStyle.equalsIgnoreCase("Transformational Leadership")){//start if

      return ("Transformational leaders inspire and motivate their teams by focusing on a shared vision, innovation, and personal growth. They challenge their team to exceed expectations and often lead by example.");
      
    }//end if

    
    if (leadershipStyle.equalsIgnoreCase("Democratic Leadership")){//start if

      return ("Democratic leaders encourage participation and collaboration in decision-making. They value input from their team and ensure everyone feels heard.");
      
    }//end if


    if (leadershipStyle.equalsIgnoreCase("Servant Leadership")){//start if

      return ("Servant leaders prioritize the needs and development of their team members above all else. They lead through empathy, support, and fostering a sense of community.");
    }//end if


      if (leadershipStyle.equalsIgnoreCase("Situational Leadership")){//start if

      return ("Situational leaders adapt their leadership style based on the needs of the team and the situation. They are flexible and can switch between being directive, supportive, or collaborative as needed.");
      
    }//end if

    //---Defolt return-----------
    else{//start else 

        return("No description");
    }//end else 
    
  }//end method




  
  
  

  
}//End Class