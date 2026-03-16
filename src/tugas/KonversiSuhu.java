package tugas;
public class KonversiSuhu {
    double celcius, fahrenheit;
    
    public KonversiSuhu(double celcius, double fahrenheit) {
        this.celcius = celcius;
        this.fahrenheit = fahrenheit;
    }
    
    public double toFahrenheit(){
        return((celcius * 1.8) + 32);
    }
    
    public double toCelcius(){
        return((fahrenheit - 32) / 1.8);
    }
    
    public double getCelcius() {
        return celcius;
    }
    
    public void setCelcius(double celcius) {
        this.celcius = celcius;
    }
    
    public double getFahrenheit() {
        return fahrenheit;
    }
    
    public void setFahrenheit(double fahrenheit) {
        this.fahrenheit = fahrenheit;
    }
}
