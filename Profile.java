package quiz;

public class Profile{//Start Profile Class

  private String name;
  private static String personalityGroup="";
  private static String leadershipGroup="";
  public static String career="";

  
//--------Overriding constroctor----------
  
  public Profile(){//Start constroctor

    this.name="";
    
  }//End constroctor

//--------Overloading constroctor----------

  public Profile(String name){//Start constroctor

    this.name=name;
    
  }//End constroctor

//----------Getters---------------------

  public String getName(){//Start get

    return this.name;
    
  }//end get


  public static String getPersonalityGroup(){//Start get

    return personalityGroup;
    
  }//end get

  public static String getLeadershipGroup(){//Start get

    return leadershipGroup;
    
  }//end get

  public static String getCareer(){//Start get

    return career;
    
  }//end get

//---------Setters---------------------------

  public void setName(String name){//start set

    this.name=name;
    
  }//end set



//------------Method to identify PersonalityGroup--------------------

  public static void identifyPersonalityGroup(){//startmethod

          if(Result.getPersonalityType().equalsIgnoreCase("INTJ")||Result.getPersonalityType().equalsIgnoreCase("INTP")||Result.getPersonalityType().equalsIgnoreCase("ENTJ")||Result.getPersonalityType().equalsIgnoreCase("ENTP")){//start if Analysts

        personalityGroup="Analysts";
      
    }//end if Analysts


    if(Result.getPersonalityType().equalsIgnoreCase("INFJ")||Result.getPersonalityType().equalsIgnoreCase("INFP")||Result.getPersonalityType().equalsIgnoreCase("ENFJ")||Result.getPersonalityType().equalsIgnoreCase("ENFP")){//start if Diplomats

        personalityGroup="Diplomats";
      
    }//end if Diplomats


    if(Result.getPersonalityType().equalsIgnoreCase("ISTJ")||Result.getPersonalityType().equalsIgnoreCase("ISFJ")||Result.getPersonalityType().equalsIgnoreCase("ESTJ")||Result.getPersonalityType().equalsIgnoreCase("ESFJ")){//start if Sentinels

        personalityGroup="Sentinels";
      
    }//end if Sentinels

    if(Result.getPersonalityType().equalsIgnoreCase("ISTP")||Result.getPersonalityType().equalsIgnoreCase("ISFP")||Result.getPersonalityType().equalsIgnoreCase("ESTP")||Result.getPersonalityType().equalsIgnoreCase("ESFP")){//start if Explorers
  
          personalityGroup="Explorers";
        
      }//end if Explorers
    
  }//end method


    
    
  


//------------Method to identify LeadershipGroup--------------------


  public static void identifyLeadershipGroup(){//start method

    if(Result.getLeadershipStyle().equalsIgnoreCase("Transformational Leadership")||Result.getLeadershipStyle().equalsIgnoreCase("Democratic Leadership")){//start if
  
      leadershipGroup="LGroup1";
      
    }//end if
  
    if(Result.getLeadershipStyle().equalsIgnoreCase("Servant Leadership")||Result.getLeadershipStyle().equalsIgnoreCase("Situational Leadership")){//start if
  
      leadershipGroup="LGroup2";
      
    }//end if
  
  }//end method


//--------------Method to match career-------------------------------------


  public static void matchCareer(){//start method

    int rowlength=0;
    int collength=0;
    boolean ispersonalityGroup=false;
    boolean isFeildOfInterest=false;
    boolean isLeadershipGroup=false;


    //-----------All posible combinatipons---------------------------
    String [][] careerCombinations = {//starting assining array values

      //All Analysts combination
      
      {"Analysts","STEM","LGroup1","Software Engineer"},
      {"Analysts","STEM","LGroup2", "Data Scientist" },
      {"Analysts","Creative Arts, Media, Design","LGroup1","Game Designer"},
      {"Analysts","Creative Arts, Media, Design","LGroup2","Web Designer"},
      {"Analysts","Healthcare, Social Services, Education","LGroup1","Psychologist"},
      {"Analysts","Healthcare, Social Services, Education","LGroup2","Psychologist"},
      {"Analysts","Law, Politics, Business","LGroup1","Business Analyst" },
      {"Analysts","Law, Politics, Business","LGroup2","Business Analyst"},

      //All Diplomats combinations

      {"Diplomats","STEM","LGroup1","Data Scientist"},
      {"Diplomats","STEM","LGroup2", "Biomedical Engineer" },
      {"Diplomats","Creative Arts, Media, Design","LGroup1","Author"},
      {"Diplomats","Creative Arts, Media, Design","LGroup2","PR Specialist"},
      {"Diplomats","Healthcare, Social Services, Education","LGroup1","Social Worker"},
      {"Diplomats","Healthcare, Social Services, Education","LGroup2","Social Worker"},
      {"Diplomats","Law, Politics, Business","LGroup1","Diplomat" },
      {"Diplomats","Law, Politics, Business","LGroup2","Program Coordinator"},

      //All Sentinels combinations

      {"Sentinels","STEM","LGroup1","IT Specialist"},
      {"Sentinels","STEM","LGroup2", "Mechanical Engineer" },
      {"Sentinels","Creative Arts, Media, Design","LGroup1","Event Planner"},
      {"Sentinels","Creative Arts, Media, Design","LGroup2","Event Planner"},
      {"Sentinels","Healthcare, Social Services, Education","LGroup1"," Nurse"},
      {"Sentinels","Healthcare, Social Services, Education","LGroup2","Physical Therapist"},
      {"Sentinels","Law, Politics, Business","LGroup1","Lawyer" },
      {"Sentinels","Law, Politics, Business","LGroup2","Lawyer"},

      //All Explorers combination

      {"Explorers","STEM","LGroup1","Product Designer"},
      {"Explorers","STEM","LGroup2", "Electrical Technician" },
      {"Explorers","Creative Arts, Media, Design","LGroup1","Film Director"},
      {"Explorers","Creative Arts, Media, Design","LGroup2","Photographer"},
      {"Explorers","Healthcare, Social Services, Education","LGroup1","Doctor"},
      {"Explorers","Healthcare, Social Services, Education","LGroup2","Physical Therapist"},
      {"Explorers","Law, Politics, Business","LGroup1","Entrepreneur" },
      {"Explorers","Law, Politics, Business","LGroup2","Sales Representative"}
      
    };//end assining array values

    //---------giving rows and columes length
    rowlength=careerCombinations.length;
    collength = careerCombinations[0].length;

    //---------Seeing where user info matches combination----------------
    for(int row=0; row<rowlength; row++){//start for rows

      ispersonalityGroup=false;
      isFeildOfInterest=false;
      isLeadershipGroup=false;

      for(int col=0; col<collength; col++){//start for columes

        
        //checking for PersonalityGroup
        if(careerCombinations[row][col].equalsIgnoreCase(personalityGroup)){//start if

          ispersonalityGroup=true;
          
        }//end if

        //checking for FeildOfInterest
        if(careerCombinations[row][col].equalsIgnoreCase(Result.getFieldOfInterest())){//start if

          isFeildOfInterest=true;
          
        }//end if
        
        //Checking for LeadershipGroup
        if(careerCombinations[row][col].equalsIgnoreCase(leadershipGroup)){//start if

          isLeadershipGroup=true;
          
        }//end if

        

        //------Fining career in array------------

        if(ispersonalityGroup&&isFeildOfInterest&&isLeadershipGroup){//start if

        career=careerCombinations[row][col];
        
        }//end if
        
      }//end for colums

      
    }//end for rows

  }//end method


  //---------------------------Method to generate Profile------------------

  public static String generateProfile(){//start method

    String careerDescription="";


    

    //------------Descriptiona for Analysts----------------

    if(career.equalsIgnoreCase("Software Engineer")){//start if 

      careerDescription="Software engineers and designers research, design, evaluate, integrate and maintain software applications, technical environments, operating systems, embedded software, information warehouses and telecommunications software.";
      
    }//end if

    if(career.equalsIgnoreCase("Data Scientist")){//start if 

      careerDescription="Data scientists use statistical methods to collect and organize data. Problem-solving skills. Data scientists must devise solutions to the problems they encounter in data collection and cleaning and in developing statistical models and algorithms.";
      
    }//end if

    if(career.equalsIgnoreCase("Game Designer")){//start if 

      careerDescription="Game designers focus on the function of a game, creating systems, rules, and gameplay, and help with world-building (story and IP) to ensure it's playable, fun, and engaging. They oversee both the foundation and execution of the game mechanics and overall user experience.";
      
    }//end if

    if(career.equalsIgnoreCase("Web Designer")){//start if 

      careerDescription="A Web Designer is responsible for designing the overall layout and aesthetic for websites. Their duties include coding webpages or entire websites, meeting with clients to review website templates or refine their designs and running tests to preview layouts and website features.";
      
    }//end if

    if(career.equalsIgnoreCase("Psychologist")){//start if 

      careerDescription="Psychologists study cognitive, emotional, and social processes and behavior by observing, interpreting, and recording how people relate to one another and to their environments. They use their findings to help improve processes and behaviors.";
      
    }//end if

    if(career.equalsIgnoreCase("Business Analyst")){//start if 

      careerDescription="A business analyst plays a crucial role in an organization by liaising between IT teams and business stakeholders. Their primary responsibility is to use data analytics to comprehend corporate procedures, spot potential for development, and create plans to maximize production and efficiency.";
      
    }//end if


    

    //------------Descriptiona for Diplomats----------------

    if(career.equalsIgnoreCase("Biomedical Engineer")){//start if 

      careerDescription="Biomedical engineers focus on advances in technology and medicine to develop new devices and equipment for improving human health. For example, they might design software to run medical equipment or computer simulations to test new drug therapies.";
      
    }//end if

    if(career.equalsIgnoreCase("Author")){//start if 

      careerDescription="An author is the creator of an original work that has been published, whether that work is in written, graphic, or recorded medium.";
      
    }//end if

    if(career.equalsIgnoreCase("PR Specialist")){//start if 

      careerDescription="Public relations specialists create and maintain a positive public image for the individuals, groups, or organizations they represent. They craft media releases and develop social media programs to shape public perception of their clients and to increase awareness of each client's work and goals.";
      
    }//end if

    if(career.equalsIgnoreCase("Social Worker")){//start if 

      careerDescription="Social workers help people attain physical, mental and spiritual well-being. They also address broad social issues like oppression, discrimination, domestic violence, unemployment and poverty.";
      
    }//end if

    if(career.equalsIgnoreCase("Diplomat")){//start if 

      careerDescription="A diplomat  is a person appointed by a government, intergovernmental, or nongovernmental institution to conduct diplomacy with one or more other countrys or international organizations.";
      
    }//end if

    if(career.equalsIgnoreCase("Program Coordinator")){//start if 

      careerDescription="Program coordinators are responsible for developing effective programs, overseeing activities and details, and measuring overall success. Their duties  consist of managing various administrative tasks, tracking the budget, and ensuring that the program meets company goals.";
      
    }//end if



    
    //------------Descriptiona for Sentinels----------------

    if(career.equalsIgnoreCase("IT Specialist")){//start if 

      careerDescription="An IT Specialist manages the information technology system of an organization including computer systems, corporate data and internal networks. An IT Specialist is responsible for IT-related infrastructure and development.";
      
    }//end if

    if(career.equalsIgnoreCase("Mechanical Engineer")){//start if 

      careerDescription="Mechanical engineers design power-producing machines, such as electric generators, internal combustion engines, and steam and gas turbines, as well as power-using machines, such as refrigeration and air-conditioning systems. ";
      
    }//end if

    if(career.equalsIgnoreCase("Event Planner")){//start if 

      careerDescription="Event planners organize a variety of social and professional events, including weddings, educational conferences, and business conventions. They coordinate every detail of these events, including finances.";
      
    }//end if

    if(career.equalsIgnoreCase("Nurse")){//start if 

      careerDescription="Nurse's provide and coordinate patient care, educate patients and the public about various health conditions, and provide advice and emotional support to patients and their families.";
      
    }//end if

    if(career.equalsIgnoreCase("Physical Therapist")){//start if 

      careerDescription="Physical therapists work with patients to improve their movement and manage their pain with a treatment plan using a variety of techniques to help patients, including hands-on therapy, strengthening and stretching exercises, electrical stimulation, ultrasound and ice/heat. ";
      
    }//end if

    if(career.equalsIgnoreCase("Lawyer")){//start if 

      careerDescription="A Lawyer provides legal council and advocacy for individuals, businesses, and government organizations. Their duties typically include educating and defending clients regarding their rights, communicating with courts and other lawyers, and managing their clients' legal proceedings.";
      
    }//end if



    
    //------------Descriptiona for Explorers----------------

    if(career.equalsIgnoreCase("Product Designer")){//start if 

      careerDescription="A product designer is responsible for the user experience of a product, usually taking direction on the business goals and objectives from product management. Although typically associated with the visual/tactile aspects of a product, product designers can sometimes also play a role in the information architecture and system design of a product as well.";
      
    }//end if

    if(career.equalsIgnoreCase("Electrical Technician")){//start if 

      careerDescription="Electrical technicians play a key role in the production, installation, maintenance, and repair of electrical equipment. They may work on communication, lighting, and control systems in factories, homes, buildings, and job sites.";
      
    }//end if

    if(career.equalsIgnoreCase("Film Director")){//start if 

      careerDescription="A Film Director is a creative professional who oversees the artistic aspects of a film production. They are responsible for guiding and managing the actors and film crew, interpreting scripts, and ensuring the visual storytelling aligns with the desired narrative style.";
      
    }//end if

    if(career.equalsIgnoreCase("Photographer")){//start if 

      careerDescription="Photographers capture subjects in commercial-quality photographs. Photographers use their technical expertise, creativity, and composition skills to produce and preserve images that tell a story or record an event.";
      
    }//end if

    if(career.equalsIgnoreCase("Doctor")){//start if 

      careerDescription="Doctors diagnose and treat injuries or illnesses and address health maintenance. Physicians examine patients; take medical histories; prescribe medications; and order, perform, and interpret diagnostic tests.";
      
    }//end if

    if(career.equalsIgnoreCase("Entrepreneur")){//start if 

      careerDescription="An entrepreneur is an individual who starts and runs a business with limited resources. This individual is responsible for all the risks and rewards of their business venture. The business idea usually encompasses a new product or service rather than an existing business model.";
      
    }//end if

    if(career.equalsIgnoreCase("Sales Representative")){//start if 

      careerDescription="Sales Representatives sell products, goods, and services to new and existing customers. They build relationships with customers, pitch products or services, negotiate sales prices, contact customers throughout the sales process, and answer any questions customers have about the product.";
      
    }//end if



    //----------Returning profile-----------------------

    return ("\n\nCareer suggested: "+career+"\nPersonality Type: "+Result.getPersonalityType()+"\nField of Interest: "+Result.getFieldOfInterest()+"\nLeadership Style: "+Result.getLeadershipStyle()+"\n\nDescription Of Career: "+careerDescription+"\n\nThank you for using the career match quiz! Hope this helps you decide your career!");

    
  }//end method



  
  
  
}//End Profile Class