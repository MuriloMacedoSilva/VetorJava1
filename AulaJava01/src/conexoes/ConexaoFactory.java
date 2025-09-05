package conexoes;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexaoFactory {
	
	// metodo de conexão com o bd
	public Connection conexao() throws ClassNotFoundException, SQLException {
		// reconhecer driver
		Class.forName("oracle.jdbc.driver.OracleDriver");
		
		// retornar conexão com os nossos dados
		return DriverManager.getConnection("jdbc:oracle:thin:@oracle.fiap.com.br:1521:orcl",
				"seu usuario orscle",
				"sua senha oracle");
	}

}
