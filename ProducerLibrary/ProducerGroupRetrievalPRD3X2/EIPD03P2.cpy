      ******************************************************************
      * COPYBOOK EIPD03P2
      * SIZE -   570 - 1017370
      *
      * CREATED:        11/29/10
      * SERVICE:        PRD3X2 ICC PRODUCER group RETRIEVAL
      * OPERATION:      GetProducerIdentifierWithGroupList3X2
      * DATE FORMAT:    CCYY-MM-DD
      ******************************************************************
       01 PD03P2-MSG-REPLY.
        02 PD03P2-GET-PROD-ID-GRP-LIST.
           05 PD03P2-ERR-DATA.
              10 PD03P2-ERR-CODE                         PIC X(10).
              10 PD03P2-ERR-SVRTY-LVL-CODE               PIC X(01).
              10 PD03P2-ERR-DESC                         PIC X(255).
              10 PD03P2-ERR-FILLER1                      PIC X(75).
              10 PD03P2-ERR-SRC-ID                       PIC X(50).
              10 PD03P2-ERR-FILLER2                      PIC X(75).
           05 PD03P2-REPLY-DATA.
              10 PD03P2-PROD-ID-GRP-CNT                     PIC 9(04).
              10 PD03P2-PROD-ID-GRP OCCURS 100 TIMES
                 DEPENDING ON PD03P2-PROD-ID-GRP-CNT
                 INDEXED BY X-PD03P2-PROD-ID-GRP-X.
                 15 PD03P2-PROD-NO                          PIC X(07).
                 15 PD03P2-PROD-SUB-NO                      PIC X(05).
                 15 PD03P2-PROD-TAG-DESC                    PIC X(254).
                 15 PD03P2-PROD-FILLER                      PIC X(50).
                 15 PD03P2-PROD-GRP-CNT                     PIC 9(02).
                 15 PD03P2-PROD-GRP OCCURS 50 TIMES
                    INDEXED BY X-PD03P2-PROD-GRP.
                    20 PD03P2-PROD-GRP-NAME                 PIC X(35).
                    20 PD03P2-ORGANIZ-TYP-ABBR              PIC X(10).
                    20 PD03P2-ORGANIZ-CODE                  PIC X(10).
                    20 PD03P2-PROD-GRP-ID                   PIC X(18).
                    20 PD03P2-PROD-GRP-TYP-CODE             PIC X(03).
                    20 PD03P2-PROD-GRP-TYP-NAME             PIC X(25).
                    20 PD03P2-COMBINE-PROD-GRP-CODE         PIC X(04).
                    20 PD03P2-PROD-GRP-MEMBER-EFF-DT        PIC X(10).
                    20 PD03P2-PROD-GRP-MEMBER-EXP-DT        PIC X(10).
                    20 PD03P2-ROW-EFF-DATE                  PIC X(10).
                    20 PD03P2-ROW-EXP-DATE                  PIC X(10).
                    20 PD03P2-PROD-GRP-FILLER               PIC X(50).
                 15 PD03P2-PROD-ID-GRP-FILLER               PIC X(100).
              10 PD03P2-PROD-ID-FILLER                      PIC X(100).
