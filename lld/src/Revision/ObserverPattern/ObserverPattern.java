package Revision.ObserverPattern;

import java.util.ArrayList;

interface User{
    public void update(String video);
}

interface Subject{
    public void upload(String video);
    public void addUser(User user);
    public void removeUser(User user);
    public void notifyObserver();
}

class YoutubeChannel implements Subject{
    private String videoName;
    private ArrayList<User> list;

    public YoutubeChannel(){
        list = new ArrayList<>();
    }

    @Override
    public void addUser(User user){
        System.out.println("new user "+ user.getClass().getSimpleName() +"is added");
        list.add(user);
    }

    @Override
    public void removeUser(User user){
        System.out.println("user "+ user.getClass().getSimpleName() +"is remove");
        list.remove(user);
    }

    @Override
    public void upload(String videoName){
        this.videoName = videoName;
        System.out.println("new video is added " + videoName);
        notifyObserver();
    }

    @Override
    public void notifyObserver(){
        for(User user : list){
            user.update(videoName);
        }
    }
}

class UserSide implements User{
    @Override
    public void update(String videoName){
        System.out.println("Hi "+ this.getClass().getSimpleName() +" new video is added " + videoName);
    }
}

public class ObserverPattern {
    public void execute(){
        YoutubeChannel youtubeChannel = new YoutubeChannel();
        youtubeChannel.upload("FIEN playBoy Carti");
        UserSide user1 = new UserSide();
        UserSide user2 = new UserSide();
        UserSide user3 = new UserSide();

        youtubeChannel.addUser(user1);
        youtubeChannel.addUser(user2);
        youtubeChannel.addUser(user3);

        youtubeChannel.notifyObserver();

        youtubeChannel.removeUser(user2);
        youtubeChannel.notifyObserver();

    }
}
