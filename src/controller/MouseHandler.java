package controller;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import model.GameModel;

public class MouseHandler extends MouseAdapter {

    private final GameModel model;

    public MouseHandler(GameModel model) {
        this.model = model;
    }

    @Override
    public void mousePressed(MouseEvent e){
        model.onMousePressed(e.getX(),e.getY());
    }

    @Override
    public void mouseDragged(MouseEvent e){
        model.onMouseDragged(e.getX(),e.getY());
    }

    @Override
    public void mouseReleased(MouseEvent e){
        model.onMouseReleased(e.getX(),e.getY());
    }
}