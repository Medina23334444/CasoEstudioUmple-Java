/*PLEASE DO NOT EDIT THIS CODE*/
/*This code was generated using the UMPLE 1.35.0.7523.c616a4dce modeling language!*/



// line 32 "model.ump"
// line 89 "model.ump"
public class ArchivoEPUB extends Documento
{

  //------------------------
  // MEMBER VARIABLES
  //------------------------

  //ArchivoEPUB Attributes
  private String metadatosAccesibilidad;
  private String esquemaValidacion;
  private boolean incluyeNavegacion;
  private String recursosIncluidos;

  //ArchivoEPUB Associations
  private ValidadorAccesibilidad validadorAccesibilidad;
  private ConversorFormato conversorFormato;

  //------------------------
  // CONSTRUCTOR
  //------------------------

  public ArchivoEPUB(String aNombreArchivo, String aRutaArchivo, float aTamanio, String aVersion, int aNumeroPaginas, EstadoDocumento aEstado, String aMetadatosAccesibilidad, String aEsquemaValidacion, boolean aIncluyeNavegacion, String aRecursosIncluidos, ValidadorAccesibilidad aValidadorAccesibilidad, ConversorFormato aConversorFormato)
  {
    super(aNombreArchivo, aRutaArchivo, aTamanio, aVersion, aNumeroPaginas, aEstado);
    metadatosAccesibilidad = aMetadatosAccesibilidad;
    esquemaValidacion = aEsquemaValidacion;
    incluyeNavegacion = aIncluyeNavegacion;
    recursosIncluidos = aRecursosIncluidos;
    boolean didAddValidadorAccesibilidad = setValidadorAccesibilidad(aValidadorAccesibilidad);
    if (!didAddValidadorAccesibilidad)
    {
      throw new RuntimeException("Unable to create archivoEPUB due to validadorAccesibilidad. See https://manual.umple.org?RE002ViolationofAssociationMultiplicity.html");
    }
    boolean didAddConversorFormato = setConversorFormato(aConversorFormato);
    if (!didAddConversorFormato)
    {
      throw new RuntimeException("Unable to create archivoEPUB due to conversorFormato. See https://manual.umple.org?RE002ViolationofAssociationMultiplicity.html");
    }
  }

  //------------------------
  // INTERFACE
  //------------------------

  public boolean setMetadatosAccesibilidad(String aMetadatosAccesibilidad)
  {
    boolean wasSet = false;
    metadatosAccesibilidad = aMetadatosAccesibilidad;
    wasSet = true;
    return wasSet;
  }

  public boolean setEsquemaValidacion(String aEsquemaValidacion)
  {
    boolean wasSet = false;
    esquemaValidacion = aEsquemaValidacion;
    wasSet = true;
    return wasSet;
  }

  public boolean setIncluyeNavegacion(boolean aIncluyeNavegacion)
  {
    boolean wasSet = false;
    incluyeNavegacion = aIncluyeNavegacion;
    wasSet = true;
    return wasSet;
  }

  public boolean setRecursosIncluidos(String aRecursosIncluidos)
  {
    boolean wasSet = false;
    recursosIncluidos = aRecursosIncluidos;
    wasSet = true;
    return wasSet;
  }

  public String getMetadatosAccesibilidad()
  {
    return metadatosAccesibilidad;
  }

  public String getEsquemaValidacion()
  {
    return esquemaValidacion;
  }

  public boolean getIncluyeNavegacion()
  {
    return incluyeNavegacion;
  }

  public String getRecursosIncluidos()
  {
    return recursosIncluidos;
  }
  /* Code from template attribute_IsBoolean */
  public boolean isIncluyeNavegacion()
  {
    return incluyeNavegacion;
  }
  /* Code from template association_GetOne */
  public ValidadorAccesibilidad getValidadorAccesibilidad()
  {
    return validadorAccesibilidad;
  }
  /* Code from template association_GetOne */
  public ConversorFormato getConversorFormato()
  {
    return conversorFormato;
  }
  /* Code from template association_SetOneToMany */
  public boolean setValidadorAccesibilidad(ValidadorAccesibilidad aValidadorAccesibilidad)
  {
    boolean wasSet = false;
    if (aValidadorAccesibilidad == null)
    {
      return wasSet;
    }

    ValidadorAccesibilidad existingValidadorAccesibilidad = validadorAccesibilidad;
    validadorAccesibilidad = aValidadorAccesibilidad;
    if (existingValidadorAccesibilidad != null && !existingValidadorAccesibilidad.equals(aValidadorAccesibilidad))
    {
      existingValidadorAccesibilidad.removeArchivoEPUB(this);
    }
    validadorAccesibilidad.addArchivoEPUB(this);
    wasSet = true;
    return wasSet;
  }
  /* Code from template association_SetOneToOptionalOne */
  public boolean setConversorFormato(ConversorFormato aNewConversorFormato)
  {
    boolean wasSet = false;
    if (aNewConversorFormato == null)
    {
      //Unable to setConversorFormato to null, as archivoEPUB must always be associated to a conversorFormato
      return wasSet;
    }
    
    ArchivoEPUB existingArchivoEPUB = aNewConversorFormato.getArchivoEPUB();
    if (existingArchivoEPUB != null && !equals(existingArchivoEPUB))
    {
      //Unable to setConversorFormato, the current conversorFormato already has a archivoEPUB, which would be orphaned if it were re-assigned
      return wasSet;
    }
    
    ConversorFormato anOldConversorFormato = conversorFormato;
    conversorFormato = aNewConversorFormato;
    conversorFormato.setArchivoEPUB(this);

    if (anOldConversorFormato != null)
    {
      anOldConversorFormato.setArchivoEPUB(null);
    }
    wasSet = true;
    return wasSet;
  }

  public void delete()
  {
    ValidadorAccesibilidad placeholderValidadorAccesibilidad = validadorAccesibilidad;
    this.validadorAccesibilidad = null;
    if(placeholderValidadorAccesibilidad != null)
    {
      placeholderValidadorAccesibilidad.removeArchivoEPUB(this);
    }
    ConversorFormato existingConversorFormato = conversorFormato;
    conversorFormato = null;
    if (existingConversorFormato != null)
    {
      existingConversorFormato.setArchivoEPUB(null);
    }
    super.delete();
  }


  public String toString()
  {
    return super.toString() + "["+
            "metadatosAccesibilidad" + ":" + getMetadatosAccesibilidad()+ "," +
            "esquemaValidacion" + ":" + getEsquemaValidacion()+ "," +
            "incluyeNavegacion" + ":" + getIncluyeNavegacion()+ "," +
            "recursosIncluidos" + ":" + getRecursosIncluidos()+ "]" + System.getProperties().getProperty("line.separator") +
            "  " + "validadorAccesibilidad = "+(getValidadorAccesibilidad()!=null?Integer.toHexString(System.identityHashCode(getValidadorAccesibilidad())):"null") + System.getProperties().getProperty("line.separator") +
            "  " + "conversorFormato = "+(getConversorFormato()!=null?Integer.toHexString(System.identityHashCode(getConversorFormato())):"null");
  }
}