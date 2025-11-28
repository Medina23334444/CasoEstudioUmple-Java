/*PLEASE DO NOT EDIT THIS CODE*/
/*This code was generated using the UMPLE 1.35.0.7523.c616a4dce modeling language!*/



// line 11 "model.ump"
// line 79 "model.ump"
public class Documento
{

  //------------------------
  // ENUMERATIONS
  //------------------------

  public enum EstadoDocumento { PENDIENTE, VALIDADO, CONVERTIDO, NO_CONVERTIDO, EN_PROCESO }

  //------------------------
  // MEMBER VARIABLES
  //------------------------

  //Documento Attributes
  private String nombreArchivo;
  private String rutaArchivo;
  private float tamanio;
  private String version;
  private int numeroPaginas;
  private EstadoDocumento estado;

  //------------------------
  // CONSTRUCTOR
  //------------------------

  public Documento(String aNombreArchivo, String aRutaArchivo, float aTamanio, String aVersion, int aNumeroPaginas, EstadoDocumento aEstado)
  {
    nombreArchivo = aNombreArchivo;
    rutaArchivo = aRutaArchivo;
    tamanio = aTamanio;
    version = aVersion;
    numeroPaginas = aNumeroPaginas;
    estado = aEstado;
  }

  //------------------------
  // INTERFACE
  //------------------------

  public boolean setNombreArchivo(String aNombreArchivo)
  {
    boolean wasSet = false;
    nombreArchivo = aNombreArchivo;
    wasSet = true;
    return wasSet;
  }

  public boolean setRutaArchivo(String aRutaArchivo)
  {
    boolean wasSet = false;
    rutaArchivo = aRutaArchivo;
    wasSet = true;
    return wasSet;
  }

  public boolean setTamanio(float aTamanio)
  {
    boolean wasSet = false;
    tamanio = aTamanio;
    wasSet = true;
    return wasSet;
  }

  public boolean setVersion(String aVersion)
  {
    boolean wasSet = false;
    version = aVersion;
    wasSet = true;
    return wasSet;
  }

  public boolean setNumeroPaginas(int aNumeroPaginas)
  {
    boolean wasSet = false;
    numeroPaginas = aNumeroPaginas;
    wasSet = true;
    return wasSet;
  }

  public boolean setEstado(EstadoDocumento aEstado)
  {
    boolean wasSet = false;
    estado = aEstado;
    wasSet = true;
    return wasSet;
  }

  public String getNombreArchivo()
  {
    return nombreArchivo;
  }

  public String getRutaArchivo()
  {
    return rutaArchivo;
  }

  public float getTamanio()
  {
    return tamanio;
  }

  public String getVersion()
  {
    return version;
  }

  public int getNumeroPaginas()
  {
    return numeroPaginas;
  }

  public EstadoDocumento getEstado()
  {
    return estado;
  }

  public void delete()
  {}


  public String toString()
  {
    return super.toString() + "["+
            "nombreArchivo" + ":" + getNombreArchivo()+ "," +
            "rutaArchivo" + ":" + getRutaArchivo()+ "," +
            "tamanio" + ":" + getTamanio()+ "," +
            "version" + ":" + getVersion()+ "," +
            "numeroPaginas" + ":" + getNumeroPaginas()+ "]" + System.getProperties().getProperty("line.separator") +
            "  " + "estado" + "=" + (getEstado() != null ? !getEstado().equals(this)  ? getEstado().toString().replaceAll("  ","    ") : "this" : "null");
  }
}