package de.gwasch.code.demoproductionsystem;

import de.gwasch.code.demoproductionsystem.ui.MainFrame;
import de.gwasch.code.escframework.components.utils.InstanceAllocator;

// todo, nach langem pausieren gelten alle PLs als defekt
public class App 
{
    public static void main( String[] args )
    {
		InstanceAllocator.collectTypes();	
		new MainFrame();
    }
}
