package Ejercicio4Leo;

public class Cliente {

	// Identidad
	String Nombre;
	String Apellido;
	int DNI;
	// Contacto
	int Telf;
	String Email;
	String Direccion;
	String Localidad;
	int Cod_Post;
	// Seguridad
	int Code_Secret;
	// Categoría
	char Clase_Cliente;
	// Tarjeta
	String Tipo_Tarjeta;
	int Num_Tarjeta;
	// Billetera
	String Tipo;
	// saldoEnCuenta
	double Saldo_Cliente;
	// deudaTarjeta
	double Deuda_Tarjeta;
	


	
	public Cliente(String nombre, String apellido, int dNI, int telf, String email, String direccion, String localidad,
			int cod_Post, int code_Secret, char clase_Cliente, String tipo_Tarjeta, int num_Tarjeta, String tipo,
			double saldo_Cliente, double Deuda_Tarjeta) {
		this.Nombre = nombre;
		this.Apellido = apellido;
		this.DNI = dNI;
		this.Telf = telf;
		this.Email = email;
		this.Direccion = direccion;
		this.Localidad = localidad;
		this.Cod_Post = cod_Post;
		this.Code_Secret = code_Secret;
		this.Clase_Cliente = clase_Cliente;
		this.Tipo_Tarjeta = tipo_Tarjeta;
		this.Num_Tarjeta = num_Tarjeta;
		this.Tipo = tipo;
		this.Saldo_Cliente = saldo_Cliente;
		this.Deuda_Tarjeta = Deuda_Tarjeta;
	}

	public Cliente() {
	}

	public String Datos() {
		return "Nombre: " + Nombre + "\nApellido: " + Apellido + "\nDNI: " + DNI + "\nTelf: " + Telf + "\nEmail: "
				+ Email + "\nDireccion: " + Direccion + "\nLocalidad: " + Localidad + "\nCodigo postal: " + Cod_Post
				+ "\nCodigo secreto: " + Code_Secret + "\nCodigo cliente: " + Clase_Cliente + "\nTipo de tarjeta: " + Tipo_Tarjeta
				+ "\nNumero de tarjeta: " + Num_Tarjeta + "\nTipo: " + Tipo + "\nSaldo del Cliente: " + Saldo_Cliente
				+ "\nGasto de la Tarjeta: " + Deuda_Tarjeta ;
	}
	
	
	
	public String getNombre() {
		return Nombre;
	}

	public void setNombre(String nombre) {
		Nombre = nombre;
	}

	public String getApellido() {
		return Apellido;
	}

	public void setApellido(String apellido) {
		Apellido = apellido;
	}

	public int getDNI() {
		return DNI;
	}

	public void setDNI(int dNI) {
		DNI = dNI;
	}

	public int getTelf() {
		return Telf;
	}

	public void setTelf(int telf) {
		Telf = telf;
	}

	public String getEmail() {
		return Email;
	}

	public void setEmail(String email) {
		Email = email;
	}

	public String getDireccion() {
		return Direccion;
	}

	public void setDireccion(String direccion) {
		Direccion = direccion;
	}

	public String getLocalidad() {
		return Localidad;
	}

	public void setLocalidad(String localidad) {
		Localidad = localidad;
	}

	public int getCod_Post() {
		return Cod_Post;
	}

	public void setCod_Post(int cod_Post) {
		Cod_Post = cod_Post;
	}

	public int getCode_Secret() {
		return Code_Secret;
	}

	public void setCode_Secret(int code_Secret) {
		Code_Secret = code_Secret;
	}

	public char getClase_Cliente() {
		return Clase_Cliente;
	}

	public void setClase_Cliente(char clase_Cliente) {
		Clase_Cliente = clase_Cliente;
	}

	public String getTipo_Tarjeta() {
		return Tipo_Tarjeta;
	}

	public void setTipo_Tarjeta(String tipo_Tarjeta) {
		Tipo_Tarjeta = tipo_Tarjeta;
	}

	public int getNum_Tarjeta() {
		return Num_Tarjeta;
	}

	public void setNum_Tarjeta(int num_Tarjeta) {
		Num_Tarjeta = num_Tarjeta;
	}

	public String getTipo() {
		return Tipo;
	}

	public void setTipo(String tipo) {
		Tipo = tipo;
	}

	public double getSaldo_Cliente() {
		return Saldo_Cliente;
	}

	public void setSaldo_Cliente(double saldo_Cliente) {
		Saldo_Cliente = saldo_Cliente;
	}

	public double getDeuda_Tarjeta() {
		return Deuda_Tarjeta;
	}

	public void setDeuda_Tarjeta(double deuda_Tarjeta) {
		Deuda_Tarjeta = deuda_Tarjeta;
	}

	public void Datos_Muchachin() {
		System.out.println(Datos());
	}
	
	
	
	
}
