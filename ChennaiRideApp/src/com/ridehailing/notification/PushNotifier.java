package com.ridehailing.notification;
import com.ridehailing.model.user.User;
public final class PushNotifier implements Notifier {public void notify(User u,RideEvent e,String m){System.out.println("[PUSH to "+u.name()+"] "+m);}}
