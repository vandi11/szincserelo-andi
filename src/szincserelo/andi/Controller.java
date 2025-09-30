/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package szincserelo.andi;

import java.awt.Color;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;


/**
 *
 * @author vincz
 */
public class Controller implements ActionListener {
    
    private MainFrame mainFrm;  
    
    public Controller() {
        
        start();    
    }
    
    private void start() {
        
       mainFrm = new MainFrame();
       mainFrm.setVisible(true); 
       
       mainFrm.getExitButton().addActionListener(this);
       
       mainFrm.getRedButton().addActionListener(this);
       mainFrm.getYellowButton().addActionListener(this);
       mainFrm.getBlueButton().addActionListener(this);
       mainFrm.getGreenButton().addActionListener(this);
       mainFrm.getDefaultButton().addActionListener(this);
    }
    
    @Override
    public void actionPerformed(ActionEvent event){
        
        if  ( event.getSource() == mainFrm.getExitButton()) {
            
            System.exit(0);
            
        } else if ( event.getSource() == mainFrm.getRedButton()){
            
            mainFrm.getCenterPnl().setBackground(Color.red);
             
        } else if ( event.getSource() == mainFrm.getYellowButton()) {
            
            mainFrm.getCenterPnl().setBackground(Color.yellow); 
            
        } else if ( event.getSource() == mainFrm.getBlueButton()) {
            
            mainFrm.getCenterPnl().setBackground(Color.blue); 
            
        } else if (event.getSource() == mainFrm.getGreenButton()) {
            
            mainFrm.getCenterPnl().setBackground(Color.green);
            
        }/* else if (event.getSource() == mainFrm.getDefaultButton()) {
            
            mainFrm.getCenterPnl().setBackground(Color.LIGHT_GRAY);
        } */
        
    } 
}
