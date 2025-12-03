  Feature: automatizar un flujo happy path de la pagina CREAI

    Scenario: Reto de automatizar la pagina web CREAI

      Given la web creai este disponible
      When muestra popup cookies y doy click en el boton allow all
      And validar el logo de la marca este visible
      And validar que exista un boton de contacto
      And validar que exista la opcion Success stories
      And validar que exista la opcion About us
      And validar que exista la opcion Knowledge hub
      And posicionarse en el menu services y hacer clic en Holistic AI Strategy
      And posicionarse en el menu contact
      And en el formulario contact llenar todos los campos correspondientes para registrar










