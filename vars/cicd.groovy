def gitDownload(repo)
{
  git "https://github.com/IntelliqDevops/${repo}.git"
}
def buildArtifacts()
{
  sh "mvn package"
}
  
