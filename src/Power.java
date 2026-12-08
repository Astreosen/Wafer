import java.util.ArrayList;

public class Power extends Main{
	public ArrayList<Integer> x = new ArrayList<>();
	public ArrayList<Integer> y = new ArrayList<>();
	public double Voltage = 10;
	public double Current = 0;
	public double length = 0;
	public double temperature = 21;
	public boolean isNew = true;
	public int changedVals = 0;
	public double tol = 4;
	public int Oy = 250;
	public int Ox = 250;
	public int Lx = 40;
	public int Rx = 40;
	
	public Power(double g)
	{
		Voltage = g;
	}
	
	public void PhysicsChain()
	{
		
		for (int i = 0; i < super.cable.size(); i++)
		{
			
			if (super.cable.get(i).x.isEmpty() || super.cable.get(i).y.isEmpty())
			{
				continue;
			}
			if (((Math.abs(super.cable.get(i).x.get(0) - Ox) < tol) && (Math.abs(super.cable.get(i).y.get(0) - Oy + 18) < tol)) || ((Math.abs(super.cable.get(i).x.get(super.cable.get(i).x.size()-1) - Ox) < tol) && (Math.abs(super.cable.get(i).y.get(super.cable.get(i).y.size()-1) - Oy + 18) < tol)))
			{
				super.cable.get(i).Physics(null, Voltage, Current);

			}
		}
	}
}
