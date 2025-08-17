package com.learnjava.Interface.devices;

public class SmartPhone implements Camera,Phone,MusicPlayer{

    @Override
    public void takePhoto() {
        System.out.println("smartPhone takePhoto");
    }

    @Override
    public void recordVideo() {
        System.out.println("smartPhone recordVideo");
    }

    @Override
    public void playMusic() {
        System.out.println("musicPlayer playMusic");
    }

    @Override
    public void stopMusic() {
        System.out.println("musicPlayer stopMusic");
    }

    @Override
    public void makeCall(String number) {
        System.out.println("phone makeCall");
    }

    @Override
    public void endCall() {
        System.out.println("phone endCall");
    }
}
