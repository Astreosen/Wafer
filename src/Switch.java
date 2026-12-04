
public class Switch extends Main {
	public int Oy = 250;
	public int Ox = 350;
	public double Voltage = 0;
	public double Current = 0;
	public double Resistance = 10;
	public double temperature = 21;
	public boolean isNew = true;
	public boolean isOn = false;
	public boolean isConnected = false;
	
	public void Physics(Cabling cab)
	{
		for (int i = 0; i < super.cable.size(); i++)
		{
			if (super.cable.get(i).x.size() <= 1)
			{
				continue;
			}
			if ((((super.cable.get(i).x.get(0) == Ox - 67 && super.cable.get(i).y.get(0) == Oy) || (super.cable.get(i).x.get(super.cable.get(i).x.size() - 1) == Ox - 67 && super.cable.get(i).y.get(super.cable.get(i).y.size() - 1) == Oy)) || ((super.cable.get(i).x.get(super.cable.get(i).x.size() - 1) == Ox + 52 && super.cable.get(i).y.get(super.cable.get(i).y.size() - 1) == Oy) || (super.cable.get(i).x.get(0) == Ox + 52 && super.cable.get(i).y.get(0) == Oy))) && super.cable.get(i).Voltage !=0)
			{
				if (isOn == true)
				{
					Voltage = super.cable.get(i).Voltage;
					Current = super.cable.get(i).Current;
					isConnected = true;
					if (super.cable.get(i) == cab)
					{
						super.cable.get(i).Physics(null);
					}
				}
			}
		}
		
		if (isConnected == false)
		{
			Voltage = 0;
			Current = 0;
		}
		
		
		isConnected = false;
	}
}
