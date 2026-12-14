package SOLID;

//bad example
//public class SingleResponsibility {
//
//    public SingleResponsibility(){
//        System.out.println("this is Singal Responsibility Example");
//    }
//
//    public void ProfileCreation(){
//        System.out.println("Profile Creation Method called");
//    }
//
//    public void VidioCreation(){
//        System.out.println("Vidio Creation Method called");
//    }
//
//    public void UserAnalytics(){
//        System.out.println("User Analytics Method called");
//    }
//
//    public void Start(){
//        this.ProfileCreation();
//        this.VidioCreation();
//        this.UserAnalytics();
//    }
//}



// good example
class ProfileCreation_{
    public void ProfileCreation(){
        System.out.println("Profile Creation Method called");
    }
}

class VidioCreation_{
    public void VidioCreation(){
        System.out.println("Vidio Creation Method called");
    }
}

class UserAnalytics_{
    public void UserAnalytics(){
        System.out.println("User Analytics Method called");
    }
}

class start{
    ProfileCreation_ profileCreation_;
    VidioCreation_ vidioCreation_;
    UserAnalytics_ userAnalytics_;

    public start(ProfileCreation_ profileCreation_, VidioCreation_ vidioCreation_, UserAnalytics_ userAnalytics_){
        this.profileCreation_ = profileCreation_;
        this.vidioCreation_ = vidioCreation_;
        this.userAnalytics_ = userAnalytics_;
        System.out.println("this is Start Method");
    }

    public void start(){
        profileCreation_.ProfileCreation();
        vidioCreation_.VidioCreation();
        userAnalytics_.UserAnalytics();
    }
}

public class SingleResponsibility {
//    ProfileCreation_ profileCreation_ = new ProfileCreation_();
//    VidioCreation_ vidioCreation_ = new VidioCreation_();
//    UserAnalytics_ userAnalytics_ = new UserAnalytics_();

    public SingleResponsibility(){
        System.out.println("this is Singal Responsibility Example");
    }

    public void Start(){
//        start st = new start(profileCreation_, vidioCreation_, userAnalytics_);
        start st = new start(new ProfileCreation_(), new VidioCreation_(), new UserAnalytics_());
        st.start();
    }
}