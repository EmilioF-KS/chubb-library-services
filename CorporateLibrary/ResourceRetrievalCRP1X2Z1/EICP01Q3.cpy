      ******************************************************************
      * COPYBOOK EICP01Q3
      * SIZE - 212 - 27392 (VARIABLE)
      *
      * CREATED:        09/30/08
      * SERVICE:        CRP1X2Z1 ICC RESOURCE RETRIEVAL
      * OPERATION:      GetResourceList1X2Z1
      * DATE FORMAT:    CCYY-MM-DD
      ******************************************************************
       01 CP01Q3-MSG-REQUEST.
        02 CP01Q3-GET-RESOURCE-LIST-RQST.
           05 CP01Q3-HEADER.
              10 CP01Q3-OPERATION-NAME              PIC X(48).
              10 CP01Q3-USERID-CODE                 PIC X(08).
              10 CP01Q3-SRC-SYS-CODE                PIC X(02).
              10 CP01Q3-FILLER1                     PIC X(150).
           05 CP01Q3-REQUEST-DATA.
              10 CP01Q3-RESOURCE-CNT                PIC 9(04).
              10 CP01Q3-RESOURCE-SEARCH-INPUTS OCCURS 60 TIMES
                       DEPENDING ON CP01Q3-RESOURCE-CNT
                       INDEXED BY X-CP01Q3-RESOURCE.
                 15 CP01Q3-CP-NO                    PIC X(12).
                 15 CP01Q3-RACF-ID                  PIC X(08).
                 15 CP01Q3-EMAIL-ADDR               PIC X(256).
                 15 CP01Q3-ALT-RSRC-ID              PIC X(15).
                 15 CP01Q3-ALT-RSRC-KEY-TYP-CODE    PIC X(02).
                 15 CP01Q3-AS-OF-DATE               PIC X(10).
                 15 CP01Q3-FILLER2                  PIC X(150).
