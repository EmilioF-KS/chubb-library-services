      ******************************************************************
      * COPYBOOK EICP01Q1
      * SIZE - 648 - 26372 (VARIABLE)
      *
      * CREATED:        05/06/08
      * DESCRIPTION:    CRP1X2 GET RESOURCE LIST REQUEST
      * DATE FORMAT:    CCYY-MM-DD
      ******************************************************************
       01 CP01Q1-MSG-REQUEST.
        02 CP01Q1-GET-RESOURCE-LIST-RQST.
           05 CP01Q1-HEADER.
              10 CP01Q1-OPERATION-NAME              PIC X(48).
              10 CP01Q1-USERID-CODE                 PIC X(08).
              10 CP01Q1-SRC-SYS-CODE                PIC X(02).
              10 CP01Q1-FILLER1                     PIC X(150).
           05 CP01Q1-REQUEST-DATA.
              10 CP01Q1-RESOURCE-CNT                PIC 9(04).
              10 CP01Q1-RESOURCE-SEARCH-INPUTS OCCURS 60 TIMES
                       DEPENDING ON CP01Q1-RESOURCE-CNT
                       INDEXED BY X-CP01Q1-RESOURCE.
                 15 CP01Q1-CP-NO                    PIC X(12).
                 15 CP01Q1-RACF-ID                  PIC X(08).
                 15 CP01Q1-EMAIL-ADDR               PIC X(256).
                 15 CP01Q1-AS-OF-DATE               PIC X(10).
                 15 CP01Q1-FILLER2                  PIC X(150).
