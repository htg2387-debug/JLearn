package com.JLearn.ui;

import java.awt.event.MouseListener;

import java.awt.event.MouseEvent;


@FunctionalInterface
public interface ButtonListener extends MouseListener{

   abstract void mouseClicked(MouseEvent var1);

   default void mousePressed(MouseEvent var1){

   }
    default void mouseReleased(MouseEvent var1){

   }

    default  void mouseEntered(MouseEvent event){

    }
   
    default void mouseExited(MouseEvent var1){

   }

}
