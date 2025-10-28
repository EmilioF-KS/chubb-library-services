      ******************************************************************
      * COPYBOOK EIPD06Q2
      * SIZE -   1418
      *
      * CREATED:        06/06/17
      * SERVICE:        PRD6X1     MQ Cobol Producer Cross Reference
      *                            Retrieval Service
      * OPERATION:      GetFilteredProducerCrossRefList
      ******************************************************************
       01 PD06Q2-MSG-REQUEST.
        02 PD06Q2-GET-FPROD-XREFLST-RQST.
           05 PD06Q2-HEADER.
              10 PD06Q2-OPERATION-NAME              PIC X(48).
              10 PD06Q2-USER-ID                     PIC X(08).
              10 PD06Q2-SRC-SYS-CODE                PIC X(02).
              10 PD06Q2-FILLER1                     PIC X(150).
           05 PD06Q2-REQUEST-DATA.
              10 PD06Q2-ADDL-OPTIONS-TXT OCCURS 10 TIMES
                    INDEXED BY X-PD06Q2-ADDL-OPTIONS-TXT.
                 15 PD06Q2-ADDL-OPTION-TXT          PIC X(25).
              10 PD06Q2-RQST-INPUTS      OCCURS 10 TIMES
                    INDEXED BY X-PD06Q2-RQST-INPUTS.
                 15 PD06Q2-CHB-PROD-NO                 PIC X(07).
                 15 PD06Q2-CHB-PROD-SUB-NO             PIC X(05).
                 15 PD06Q2-PAS-SRC-PROD-CODE           PIC X(06).
                 15 PD06Q2-PAS-PROD-CATGY-CODE         PIC X(06).
                 15 PD06Q2-TAX-ID-NO                   PIC X(09).
                 15 PD06Q2-CITY-NAME                   PIC X(35).
                 15 PD06Q2-ST-PROV-ABBR                PIC X(04).
                 15 PD06Q2-PROD-BR-ABBR                PIC X(03).
                 15 PD06Q2-LOB-TYP-CODE                PIC X(01).
                 15 PD06Q2-PAS-CATGY-GRP-CODE          PIC X(03).
                 15 PD06Q2-PMS-SRC-PROD-CODE           PIC X(07).
              10 PD06Q2-FILLER                      PIC X(100).
